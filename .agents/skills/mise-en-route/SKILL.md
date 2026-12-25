---
name: mise-en-route
description: >
  Recommends ilex-market skills, agents, instructions and prompts for a user's
  role, project and agent environment. Reads the bundled generated catalogue,
  explores tags, checks compatibility and companion components, and supplies
  installation commands without executing them. Use when the user is starting
  with the marketplace, choosing components or exploring what else fits their
  project. Triggers FR: "par où commencer", "quels skills ou agents installer",
  "que proposes-tu pour mon profil", "montre le catalogue", "quels composants
  pour les tests", "mise en route du market". DO NOT USE WHEN the request is to
  execute installations, create or modify a skill, or search for an existing
  capability before authoring one (gestion-skills).
license: MIT
metadata:
  author: Docaposte
  version: "1.1.0"
  tags: "onboarding, marketplace"
---

# Mise en route du marketplace

Aide l'utilisateur à choisir un ensemble cohérent de **skills, agents,
instructions et prompts** pour son projet, puis à découvrir les compléments
utiles. Les commandes proposées viennent du catalogue généré embarqué.

## Sources et limites

- Lire [references/catalogue.md](references/catalogue.md) relativement au dossier
  de cette skill, même quand le dépôt ilex-market n'est pas cloné. Cet instantané
  fonctionne hors ligne ; annoncer sa source et la version déclarée du marketplace.
- Charger [references/lecture-catalogue.md](references/lecture-catalogue.md) pour
  naviguer entre tags et fiches, ou consulter une autre version du catalogue.
- Une commande de base est copiée depuis la fiche du composant. Son chemin ne se
  devine pas : les agents, instructions et prompts sont des fichiers avec suffixe.
- Cette skill **recommande sans exécuter d'installation**. Les connecteurs sont
  proposés uniquement pour les outils confirmés par l'utilisateur.

## Recommander ou explorer

1. **Comprendre la demande.** Réutiliser les informations déjà données. Pour une
   recommandation, compléter seulement les éléments qui changent la sélection :
   rôle(s), objectif immédiat, stack, outils utilisés et environnement agent
   (`claude`, `copilot`, `opencode`). Consulter
   [references/profils.md](references/profils.md). Si la cible reste inconnue,
   présenter les choix conditionnels et poser la question avant un bloc prêt à
   exécuter. Pour une simple exploration par tag ou type, aucune interview
   complète n'est nécessaire.
2. **Trouver les candidats.** Croiser les tags du profil et du besoin avec l'index
   du catalogue, sur les **quatre types**. Lire ensuite les fiches candidates :
   un tag est une piste, la description et ses exclusions décident de la
   pertinence. Dédupliquer par identifiant `type/slug` ; pas de plafond arbitraire.
3. **Vérifier la cohérence.** Filtrer selon l'objectif, la stack et la
   compatibilité. Suivre les liens « Accompagnements requis », y compris leurs
   propres accompagnements, en gardant les identifiants déjà visités. Ce sont
   des composants à proposer ensemble, pas une installation transitive assurée
   par APM. Si l'un exige un outil non confirmé ou est incompatible, expliquer
   la condition et garder l'ensemble hors du bloc conseillé. Ne pas forcer
   l'ajout d'un connecteur. Les agents réservés à une délégation se présentent
   avec leur parcours, pas comme des points d'entrée autonomes.
4. **Présenter une sélection utile.** Séparer **Conseillé pour commencer** et
   **Compléments selon le besoin**. Pour chaque composant : type, nom, tags,
   raison liée au contexte et commande exacte. Proposer les instructions de stack
   correspondantes lorsqu'elles existent ; ne pas choisir Java ou React pour
   une autre stack au seul motif du tag `development`. Indiquer les exclusions
   qui expliquent une absence attendue. Un composant déjà installé et identifié
   dans le projet est signalé comme tel ; ne pas proposer de mise à jour implicite.
5. **Donner les commandes et la suite.** Le bloc copiable ne contient que les
   composants conseillés et leurs accompagnements compatibles, dédupliqués,
   restant à installer. Lire [references/installation.md](references/installation.md)
   pour ajouter la cible, traiter un épinglage demandé et rappeler la nouvelle
   conversation après installation. Les compléments restent hors du bloc tant
   qu'ils ne sont pas choisis.
6. **Permettre d'élargir.** Donner le lien local du catalogue embarqué et proposer
   l'exploration d'un autre tag, type ou objectif sans refaire le questionnaire.
   Si l'utilisateur demande tout le marketplace, vérifier d'abord les fiches de
   compatibilité pour sa cible ; si certaines l'excluent, proposer un sous-ensemble
   compatible et expliquer pourquoi la commande globale ne convient pas.

## Format de sortie

Adapter la longueur au besoin ; pour une recommandation :

```md
Catalogue : embarqué · version marketplace déclarée {version}
Contexte : {rôle} · {objectif} · {stack} · {outils} · {cible}

| Type | Composant | Tags | Pourquoi | Commande |
|------|-----------|------|----------|----------|
| … | … | … | … | commande de la fiche |

Compléments selon le besoin : {composants optionnels et conditions}
Conditions ou exclusions : {seulement celles pertinentes}

À installer : {bloc de commandes de la sélection conseillée}
Après installation : ouvrir une nouvelle conversation et essayer {demande adaptée}.
Catalogue complet : {chemin réel de references/catalogue.md dans la skill installée}
```

## Références

- [Catalogue](references/catalogue.md) — consulter l'index puis les fiches utiles.
- [Profils](references/profils.md) — choisir les tags et affiner selon le contexte.
- [Lecture du catalogue](references/lecture-catalogue.md) — format, source et versions.
- [Installation](references/installation.md) — commandes, cible et dépannage court.
