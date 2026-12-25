---
name: jira
description: >
  Interact with Jira from the command line using jira-cli — create, list, view
  and edit issues, transition statuses, manage sprints and add comments. Use
  when the user wants to work with Jira tickets, issues, boards or sprints, or
  mentions a Jira key such as "MON-123", even if they don't explicitly say
  "Jira CLI". DO NOT USE WHEN the user means GitLab issues — use the gitlab
  skill instead — GitHub issues are out of scope here — nor when a fetched ticket's
  content must be analysed into requirements (expression-besoin), nor when the
  ticket must be treated end to end on an existing application — evolution
  (tma-evolution) or defect (tma-correction): this skill fetches and updates
  tickets, it does not implement them.
license: MIT
compatibility: >
  Requires Python 3.8+ and network access to the jira-cli releases. Runs on
  Linux, macOS and Windows (x86_64/arm64) — no bash, curl, tar or jq needed.
  Upstream rates Windows support as partial; the open defects are confined to
  the interactive TUI, which this skill never uses (always --plain).
metadata:
  author: Docaposte
  version: "1.2.0"
  tags: "atlassian, project-tracking"
---

# Jira CLI

Utilise la commande `jira` (jira-cli) pour interagir avec Jira.

## Prérequis

Le wrapper `scripts/jira.py` installe jira-cli (release GitHub, v1.7.0) au
premier appel, le met à jour quand la version épinglée change, vérifie son
empreinte sha256 et génère la config — aucune install manuelle. Toujours l'invoquer via Python :

```bash
python3 scripts/jira.py <commande…>    # Linux, macOS
python scripts/jira.py <commande…>     # Windows
```

Dépendance : **Python 3.8+ uniquement**. Le wrapper est portable Linux / macOS /
Windows (x86_64 et arm64) et n'utilise que la bibliothèque standard : ni `bash`,
ni `curl`, ni `tar`, ni `jq` ne sont requis sur l'hôte. Les variables
`HTTP_PROXY` / `HTTPS_PROXY` / `NO_PROXY` sont honorées nativement.

Dans les exemples ci-dessous, `jira` désigne cette invocation.

## Toujours forcer le mode non interactif

`jira issue list`, `jira sprint list` et `jira epic list` affichent **une vue
interactive (TUI) par défaut**, et `jira issue view` ouvre un pager. Un agent
tourne dans un shell non interactif : toujours passer `--plain`, sinon la
commande produit une sortie inexploitable
voire bloque. Ajouter `--no-headers` pour parser, `--raw` pour du JSON.

C'est aussi ce qui neutralise les deux bugs Windows ouverts de jira-cli
(rendu TUI cassé sous Git Bash, gel du terminal) : hors TUI, ils sont sans objet.

## Écritures (create, edit, move, comment)

Avant toute commande qui **écrit** dans Jira : afficher la commande exacte et
obtenir l'accord de l'utilisateur. Après un échec ambigu (timeout, erreur
réseau), **vérifier l'existence** (`jira issue list --plain -q"<JQL>"`) avant de
relancer une création — jamais de ré-exécution à l'aveugle.

## Commandes essentielles

```bash
# Lister les issues assignées (tous les projets)
jira issue list --plain -q"project IS NOT EMPTY AND assignee = currentUser()"

# Lister les issues d'un projet spécifique
jira issue list --plain -p MON-PROJET -a $(jira me)

# Sortie parsable (sans en-têtes, colonnes choisies) ou JSON brut
jira issue list --plain --no-headers --columns key,status,summary -p MON-PROJET
jira issue list --raw -p MON-PROJET

# Créer une issue
jira issue create --project MON-PROJET --type Bug --summary "Titre du bug"

# Voir le détail d'une issue
jira issue view MON-123 --plain

# Changer le statut
jira issue move MON-123 "In Progress"

# Lister les sprints actifs
jira sprint list --plain --project MON-PROJET --state active

# Ajouter une issue à un sprint
jira sprint add SPRINT_ID MON-123

# Ajouter un commentaire
jira issue comment add MON-123 "Mon commentaire"
```

## Hiérarchie (sous-tâches et epics)

```bash
# Créer une sous-tâche rattachée à un ticket parent
# (le flag -P/--parent est obligatoire pour le type Sub-task)
jira issue create -p MON-PROJET -tSub-task -PMON-123 -s"Titre de la sous-tâche"

# Créer un epic (le flag -n/--name est requis en plus du résumé)
jira epic create -p MON-PROJET -n"Nom de l'epic" -s"Résumé de l'epic"

# Rattacher des issues existantes à un epic
jira epic add MON-100 MON-123 MON-124
```

En cas de doute sur un flag, vérifier avec `jira issue create --help` /
`jira epic --help` (syntaxe jira-cli v1.7.0).

## Variables d'environnement attendues

- `JIRA_API_TOKEN` — token PAT Jira, fourni via l'environnement. Un PAT hérite
  des droits du compte qui le crée : pour un usage par un agent IA, préférer un
  PAT issu d'un compte aux droits minimaux (lecture seule si l'écriture n'est
  pas requise) et à expiration courte, afin de limiter les modifications
  accidentelles — pendant du `CONFLUENCE_READ_ONLY` de confluence-cli
- `JIRA_AUTH_TYPE=bearer` — authentification par PAT
- `JIRA_SERVER` — URL de l'instance Jira (optionnel ; défaut : `https://jira.docaposte.fr`)

## Notes

- La config (`~/.config/.jira/.config.yml`) est générée automatiquement au premier appel — pas besoin de `jira init`
- Le wrapper exporte `JIRA_CONFIG_FILE` vers ce fichier, donc jira-cli le trouve sans dépendre de `XDG_CONFIG_HOME`
- Le login est résolu automatiquement depuis le PAT (appel `/myself`)
- Utiliser `jira --help` pour lister toutes les commandes disponibles

## Limites connues

- La config auto-générée ne contient ni `board.id` ni `project.key` (pas de `jira init`
  interactif). En conséquence, `jira sprint list` peut ne rien renvoyer tant qu'aucun
  board n'est ciblé. Contournement : passer `--project MON-PROJET` (voire préciser le
  board) sur les commandes de sprint, ou compléter manuellement `board.id` / `project.key`
  dans `~/.config/.jira/.config.yml`.
- L'ajout de commentaire prend le corps en argument **positionnel** :
  `jira issue comment add ISSUE-KEY "corps"`. Le flag `--comment` n'existe pas en v1.7.0.
