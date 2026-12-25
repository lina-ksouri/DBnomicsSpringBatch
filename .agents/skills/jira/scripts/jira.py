#!/usr/bin/env python3
"""Wrapper jira-cli : installe le binaire officiel au premier appel, le met a
jour quand la version epinglee change, puis le lance.

Portable Linux / macOS / Windows. Stdlib uniquement — aucune dépendance à
installer, aucun `curl`/`tar`/`jq` requis sur l'hôte.

Usage : python3 scripts/jira.py <arguments jira-cli...>
"""

import hashlib
import json
import os
import platform
import posixpath
import shutil
import stat
import subprocess
import sys
import tarfile
import tempfile
import urllib.error
import urllib.request
import zipfile
from pathlib import Path

VERSION = "1.7.0"
DEFAULT_BASE_URL = "https://github.com/ankitpokhrel/jira-cli/releases/download"
DEFAULT_SERVER = "https://jira.docaposte.fr"

# (os, arch) -> (nom de l'asset, empreinte sha256).
# Empreintes officielles, vérifiées LOCALEMENT : même un miroir interne défini
# via JIRA_CLI_BASE_URL doit servir ces octets exacts, sinon l'installation est
# rejetée. Au bump de version, régénérer depuis :
#   <base>/v<version>/checksums.txt
ASSETS = {
    ("linux", "x86_64"): (
        "jira_{v}_linux_x86_64.tar.gz",
        "b5e0ba4804f3f11f92c483d9a6ea9ebccec1c735cd2e12b0440cab9d7afd626a",
    ),
    ("linux", "arm64"): (
        "jira_{v}_linux_arm64.tar.gz",
        "80aa3cc02790892b29e1580a8e49eb49a6550815b362c5ef8c05aea1dee73a95",
    ),
    ("macOS", "x86_64"): (
        "jira_{v}_macOS_x86_64.tar.gz",
        "c2cb2f6b440522ec73439ec9a10f4a194b78e4c409341d18da3f91dfef59d090",
    ),
    ("macOS", "arm64"): (
        "jira_{v}_macOS_arm64.tar.gz",
        "f9c75d1b242a4cbd78fc49c00c9854c3856f1bd421bdf196c567b3bb71ccf527",
    ),
    ("windows", "x86_64"): (
        "jira_{v}_windows_x86_64.zip",
        "84b205a187ff498533088a8077a294e4245323a66b33f2d963430d27323923a2",
    ),
}


def warn(message):
    print(message, file=sys.stderr)


def fail(message, code=1):
    print("[X] " + message, file=sys.stderr)
    sys.exit(code)


def is_windows():
    # platform.system() plutot qu'os.name : meme resultat en production, mais
    # interrogeable, donc les trois cibles restent testables depuis une seule.
    return platform.system() == "Windows"


def state_dir(*parts):
    """Répertoire de données par utilisateur, conforme à chaque OS."""
    if is_windows():
        base = os.environ.get("LOCALAPPDATA") or str(Path.home() / "AppData" / "Local")
        return Path(base).joinpath("ilex-market", *parts)
    return Path.home().joinpath(*parts)


BINARY = state_dir(".local", "bin") / ("jira-bin.exe" if is_windows() else "jira-bin")
CONFIG_FILE = state_dir(".config", ".jira") / ".config.yml"


def detect_target():
    """Résout (os, arch) au nommage exact des assets jira-cli."""
    machine = platform.machine().lower()
    if machine in ("x86_64", "amd64", "x64"):
        arch = "x86_64"
    elif machine in ("aarch64", "arm64"):
        arch = "arm64"
    else:
        fail(
            "Architecture non supportee : {0}. "
            "Assets disponibles : x86_64, arm64.".format(platform.machine())
        )

    system = platform.system()
    if system == "Linux":
        os_key = "linux"
    elif system == "Darwin":
        os_key = "macOS"
    elif system == "Windows":
        os_key = "windows"
        if arch == "arm64":
            # jira-cli ne publie pas d'asset Windows arm64. L'emulation x64 de
            # Windows on ARM execute le binaire x86_64 sans surcouche.
            warn("[!] Windows arm64 : bascule sur le binaire x86_64 (emulation).")
            arch = "x86_64"
    else:
        fail(
            "Systeme non supporte : {0}. "
            "Cibles supportees : Linux, macOS, Windows.".format(system)
        )

    if (os_key, arch) not in ASSETS:
        fail("Aucun binaire jira-cli publie pour {0}/{1}.".format(os_key, arch))
    return os_key, arch


def fetch(url, dest):
    """Telecharge `url` vers `dest`.

    urllib honore nativement HTTP_PROXY / HTTPS_PROXY / NO_PROXY, y compris le
    tunnel CONNECT pour HTTPS — pas de contournement de proxy a prevoir.
    """
    try:
        with urllib.request.urlopen(url, timeout=180) as response:
            with open(dest, "wb") as out:
                shutil.copyfileobj(response, out)
    except (urllib.error.URLError, OSError) as exc:
        fail("Telechargement de jira-cli echoue ({0}) : {1}".format(url, exc))


def sha256_of(path):
    digest = hashlib.sha256()
    with open(path, "rb") as handle:
        for chunk in iter(lambda: handle.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def pick_member(names, wanted):
    """Retrouve le membre d'archive dont le nom de fichier est dans `wanted`.

    On cible le basename plutot qu'un chemin fige : le prefixe de dossier des
    archives goreleaser embarque l'OS et l'architecture, et changerait a chaque
    cible. Aucun chemin issu de l'archive n'est utilise pour ecrire sur disque,
    ce qui ecarte toute traversee de repertoire.
    """
    for name in names:
        if posixpath.basename(name.replace("\\", "/")) in wanted:
            return name
    fail(
        "Binaire introuvable dans l'archive (attendu : {0}).".format(
            ", ".join(sorted(wanted))
        )
    )


def extract_binary(archive, basenames, dest):
    if archive.name.endswith(".zip"):
        with zipfile.ZipFile(archive) as bundle:
            member = pick_member(bundle.namelist(), basenames)
            with bundle.open(member) as src, open(dest, "wb") as out:
                shutil.copyfileobj(src, out)
    else:
        with tarfile.open(archive, "r:gz") as bundle:
            member = pick_member(bundle.getnames(), basenames)
            src = bundle.extractfile(member)
            if src is None:
                fail("Membre d'archive illisible : {0}".format(member))
            with src, open(dest, "wb") as out:
                shutil.copyfileobj(src, out)
    mode = os.stat(dest).st_mode
    os.chmod(dest, mode | stat.S_IXUSR | stat.S_IXGRP | stat.S_IXOTH)


def installed_version():
    """Version du binaire deja installe, lue depuis le fichier temoin.

    Le chemin du binaire n'encode pas la version : sans temoin, un bump de
    VERSION serait sans effet pour les postes deja installes (y compris pour
    un correctif de securite du CLI). Retourne "" si le temoin est absent —
    install anterieure a ce mecanisme — ce qui force une reinstallation.
    """
    stamp = BINARY.with_name(BINARY.name + ".version")
    try:
        return stamp.read_text(encoding="utf-8").strip()
    except OSError:
        return ""


def ensure_binary():
    current = installed_version()
    if BINARY.exists() and current == VERSION:
        return
    if BINARY.exists():
        warn(
            "[>] jira-cli installe ({0}) != v{1} attendu — mise a jour.".format(
                current or "version inconnue", VERSION
            )
        )
    os_key, arch = detect_target()
    template, expected = ASSETS[(os_key, arch)]
    asset = template.format(v=VERSION)
    base = os.environ.get("JIRA_CLI_BASE_URL", DEFAULT_BASE_URL).rstrip("/")
    url = "{0}/v{1}/{2}".format(base, VERSION, asset)

    warn("[>] Telechargement jira-cli v{0} ({1}/{2})...".format(VERSION, os_key, arch))
    BINARY.parent.mkdir(parents=True, exist_ok=True)
    with tempfile.TemporaryDirectory() as workdir:
        archive = Path(workdir) / asset
        fetch(url, archive)
        actual = sha256_of(archive)
        if actual != expected:
            fail(
                "Empreinte sha256 invalide pour {0} — telechargement rejete.\n"
                "    attendu : {1}\n"
                "    obtenu  : {2}".format(asset, expected, actual)
            )
        staged = Path(workdir) / BINARY.name
        extract_binary(archive, {"jira", "jira.exe"}, staged)
        os.replace(str(staged), str(BINARY))
    # Temoin ecrit apres le binaire : en cas d'interruption entre les deux, le
    # prochain lancement reinstalle simplement (auto-reparant).
    BINARY.with_name(BINARY.name + ".version").write_text(
        VERSION + "\n", encoding="utf-8"
    )
    warn("[ok] jira-cli pret (sha256 verifie)")


def resolve_login(server):
    """Resout le login via /myself, pour eviter le `jira init` interactif."""
    token = os.environ.get("JIRA_API_TOKEN")
    if not token:
        return ""
    request = urllib.request.Request(
        server + "/rest/api/2/myself",
        headers={"Authorization": "Bearer " + token, "Accept": "application/json"},
    )
    try:
        with urllib.request.urlopen(request, timeout=30) as response:
            return json.loads(response.read().decode("utf-8")).get("name", "") or ""
    except (urllib.error.URLError, OSError, ValueError):
        return ""


def ensure_config():
    """Genere la config jira-cli si absente.

    Pas de projet ni de board par defaut : passer -p, ou -q "project IS NOT
    EMPTY" pour du cross-projet. `jira sprint list` peut donc ne rien renvoyer
    tant qu'aucun board n'est cible.
    """
    if CONFIG_FILE.exists():
        return
    server = os.environ.get("JIRA_SERVER", DEFAULT_SERVER).rstrip("/")
    login = resolve_login(server)
    if not login:
        warn("[!] Impossible de resoudre le login Jira — verifier JIRA_API_TOKEN")
    CONFIG_FILE.parent.mkdir(parents=True, exist_ok=True)
    CONFIG_FILE.write_text(
        "installation: Local\n"
        "server: {0}\n"
        "login: {1}\n"
        "auth_type: {2}\n".format(
            server, login, os.environ.get("JIRA_AUTH_TYPE", "bearer")
        ),
        encoding="utf-8",
    )
    warn("[ok] Config jira-cli generee (login: {0})".format(login or "<non resolu>"))


def main():
    ensure_binary()
    ensure_config()
    env = dict(os.environ)
    # Pointer jira-cli sur notre config sans dependre de XDG_CONFIG_HOME.
    env["JIRA_CONFIG_FILE"] = str(CONFIG_FILE)
    # subprocess plutot qu'os.execv : os.execv ne remplace pas le processus sous
    # Windows et y perdrait la propagation du code de retour.
    completed = subprocess.run([str(BINARY)] + sys.argv[1:], env=env)
    return completed.returncode


if __name__ == "__main__":
    sys.exit(main())
