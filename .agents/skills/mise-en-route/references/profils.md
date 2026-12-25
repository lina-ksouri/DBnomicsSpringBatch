# Profils et critères de sélection

Les profils pointent vers les **tags du catalogue**, sur les quatre types de
composants. Les identifiants et commandes sont toujours lus dans leurs fiches.
Un tag donne des candidats : la pertinence dépend aussi de l'objectif, des
exclusions, de la stack et de la compatibilité. Réutiliser le contexte connu.

## Rôles et objectifs

| Rôle ou besoin | Tags à explorer | Affinage |
|----------------|-----------------|----------|
| Analyste fonctionnel / Business analyst | `business-analysis`, `requirements` | Expression du besoin ou cadrage ; prompts de lancement si pertinents |
| Product Owner / Product Manager | `product-ownership`, `product-backlog`, `agile` | Structuration et priorisation du backlog |
| Développeur | `development`, `implementation`, `code-generation`, `code-review` | Stack réelle, implémentation ou revue ; VSA seulement si adoptée |
| QA / Testeur | `quality-assurance`, `testing`, `test-management`, `code-review` | Planifier, concevoir ou automatiser des tests ; agents et instructions associés |
| DevOps / Ingénieur CI | `devops`, `scm`, `automation` | CI et dépôt ; outils à confirmer avant les connecteurs |
| Mainteneur / TMA | `tma`, `maintenance`, `troubleshooting` | Évolution, anomalie tracée ou diagnostic isolé |
| Architecte | `architecture`, `reverse-engineering`, `research` | Choix d'architecture, revue VSA, rétro-documentation ou recherche sourcée |
| Référent accessibilité | `accessibility`, `wcag`, `aria`, `rgaa` | Audit, périmètre et référentiel |
| Rédacteur technique | `documentation` | Documentation de l'existant ou publication ; ne pas ajouter tous les agents de recherche |
| Livraison d'une feature de bout en bout | `orchestration`, `feature-pipeline` | Parcours complet et accompagnements ; vérifier outils et environnement |

Un utilisateur peut cumuler plusieurs rôles ou demander directement un tag,
un type ou une capacité. Un rôle absent de cette table peut être rapproché des
descriptions existantes ; si aucune ne correspond, expliquer le manque.

## Contexte du projet

- **Stack** : retenir les instructions dont la description et `applyTo`
  correspondent au projet. Java/Spring et React/TypeScript sont des exemples
  couverts, pas des choix imposés. Le tag `frontend` seul ne prouve pas React.
- **Phase** : départager expression du besoin, cadrage, backlog, implémentation,
  plan/conception/automatisation des tests, maintenance et revue. Un tag commun
  ne rend pas tous les composants utiles immédiatement.
- **Outils confirmés** : `jira`, `gitlab` et `confluence` ne sont ajoutés que
  pour les outils déclarés. Cela vaut aussi lorsqu'un parcours les exige :
  une dépendance de parcours ne constitue pas une confirmation utilisateur.
- **Environnement agent** : recueillir la cible APM existante ou la demander.
  Lire les compatibilités des fiches, y compris celles des accompagnements.
- **Composants déjà présents** : utiliser le manifeste/lockfile et les sorties
  installées si accessibles ; ne pas supposer leur présence ou leur version.

## Composer la sélection

Faire l'union des candidats, dédupliquer par `type/slug`, puis justifier chaque
choix par une information du projet. Inclure les accompagnements requis des
composants conseillés et appliquer à chacun les mêmes filtres.

Les agents spécialisés consomment des skills et parfois des instructions :
les proposer ensemble quand les fiches le demandent. Les instructions de stack
restent conditionnelles à la stack. Un agent de délégation interne n'est pas un
assistant autonome à recommander à tout utilisateur portant le même tag.

Si un accompagnement manque, est incompatible ou requiert un outil non confirmé,
présenter le parcours comme conditionnel, sans le glisser dans le bloc conseillé.
Les compléments facultatifs restent séparés jusqu'à leur sélection.
