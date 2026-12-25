---
description: >-
  Entry-point slash-command that launches the end-to-end functional framing
  (cadrage) workflow, sequencing the analyst from objectives through to the
  Spécification Fonctionnelle Générale (SFG). Runs the single cadrage-fonctionnel
  skill, one deliverable at a time, each closed by the shared quality-gate self-review.
argument-hint: "[chemin d'un CDC ou d'un besoin validé — optionnel]"
license: MIT
metadata:
  author: Docaposte
  version: "1.0.1"
  tags: "business-analysis, requirements, sdlc"
  requires: "skills/cadrage-fonctionnel"
---

# Run functional framing (cadrage)

Ce prompt est le point d'entrée slash-command du **cadrage fonctionnel**. Il amorce
le parcours unique porté par la skill `cadrage-fonctionnel` : un rôle mono-analyste
qui transforme un besoin validé ou un CDC dont la maturité a été actée en une
**Spécification Fonctionnelle Générale (SFG)**, en déroulant en interne le chemin
objectifs → SFG, un livrable à la fois.

Le séquencement, le détail des étapes et les règles de validation appartiennent à la
skill `cadrage-fonctionnel`. Ce prompt ne les recopie pas : il met le harness en
posture analyste, vérifie le critère de démarrage (voir Préconditions), puis lance la
skill. Charge et suis la skill `cadrage-fonctionnel`.

## Préconditions

Une vision et/ou un CDC servent de point de départ, idéalement issus d'une capture de
besoin validée (skill `expression-besoin`). Les entrées amont (`BN-*`, `UCM-*`,
`REQ-F-*`, `REQ-NF-*`) sont optionnelles : tracées si elles existent, jamais inventées.
Le démarrage s'appuie sur un critère explicite : soit le verdict de `02_maturity.md`
(Option A — cadrage direct, consignée en `DEC-*`), soit une confirmation humaine
explicite de démarrage à blanc (qui vaut matière minimale et ouvre le mode questions).
En l'absence totale de matière **sans confirmation humaine de démarrage à blanc**, ne pas
démarrer le cadrage : renvoyer vers la skill `expression-besoin` (cohérent avec son
« DO NOT USE WHEN ») ; le mode questions uniquement est réservé à la matière partielle
ou au démarrage à blanc confirmé.

## Lancement

1. Adopter le rôle d'analyste fonctionnel pour toute la durée du parcours (même
   contexte, même périmètre d'outils du début à la fin — pas de changement de rôle
   d'agent, pas de délégation à un sous-agent).
2. Confirmer brièvement le point de départ avec l'humain : un besoin validé, un CDC dont
   le verdict de maturité (`02_maturity.md`, Option A) acte le cadrage direct, ou un
   démarrage à blanc explicitement confirmé. Proposer, ne pas imposer.
3. Charger la skill `cadrage-fonctionnel` et la laisser dérouler le parcours objectifs
   → SFG. La skill produit **un seul livrable à la fois**, lui applique la revue qualité
   partagée (`references/quality-gate.md`), puis enchaîne directement sur le suivant.
   Ne jamais pré-charger l'ensemble du parcours.

## Règles du parcours

- L'humain pilote toute décision de priorisation et de périmètre (méthode de priorité,
  arbitrages MoSCoW / lot différé, inclusion/exclusion d'une feature) — **sans bloquer le flux** : le
  livrable propose un arbitrage argumenté, le consigne (`DEC-*`) et enchaîne ; l'humain
  peut le réviser a posteriori.
- Reprise possible : reprendre directement à un livrable donné en supposant les
  livrables amont déjà produits. Si un livrable amont manque, le signaler et proposer
  de revenir en arrière.
- Livrable optionnel : si un CDC solide couvre déjà l'entrée d'un livrable, consigner la
  décision (`DEC-*` dans `00_glossary.md`) et passer au suivant — ne pas regénérer
  mécaniquement.
- La SFG n'invente rien : chaque section provient d'un livrable amont ; une section sans
  source est marquée « Non disponible / voir cadrage ».

## Pour un livrable isolé

Si l'humain ne veut qu'un seul livrable (uniquement les objectifs, uniquement les
personas, uniquement la SFG…), la skill `cadrage-fonctionnel` sait produire n'importe
quel livrable seul : l'invoquer en ciblant ce livrable, sans dérouler le parcours
complet.

## Suite

À l'issue du parcours, la SFG (`07_SFG.md`) a vocation à alimenter la découverte de backlog
(skill `backlog-produit`). Une fois la SFG validée, proposer `backlog-produit` comme
prochaine étape ; sinon, livrer la SFG comme livrable terminal.
