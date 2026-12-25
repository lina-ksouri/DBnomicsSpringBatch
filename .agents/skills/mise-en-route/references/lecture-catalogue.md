# Lecture du catalogue

## Source à utiliser

Le fichier **`catalogue.md` dans ce dossier de références** est livré avec la
skill. Le lire en priorité dans un projet consommateur, sans requête réseau.
Son chemin est relatif à la skill installée, pas au répertoire courant.
C'est une copie générée de `docs/catalog.md`, vérifiée avec elle en CI.

Dans un checkout identifié du marketplace, `docs/catalog.md` peut servir à
examiner les changements locaux. Annoncer alors « catalogue du checkout local ».
Ne pas prendre un fichier homonyme d'un projet consommateur pour le catalogue.

Si l'utilisateur veut les nouveautés, consulter explicitement le catalogue
sur la référence choisie du dépôt `DocaposteInno/ilex-market` :
`https://raw.githubusercontent.com/DocaposteInno/ilex-market/main/docs/catalog.md`
représente **main**, pas forcément une release. Pour une release, utiliser son
vrai tag vérifié à la place de `main`. Utiliser l'accès GitHub authentifié déjà
configuré si le dépôt le nécessite ; ne jamais demander un secret dans le chat.

Sur échec réseau, conserver l'instantané embarqué et annoncer sa provenance.
S'il manque aussi, essayer le checkout identifié ou l'accès distant ; si aucune
source n'est disponible, signaler le manque et demander son emplacement. Ne pas
inventer de composants. Une recommandation utilise un seul catalogue : ne pas
mélanger des fiches de références différentes.

## Naviguer et extraire

1. `## Index par tag` contient des sections `### <tag>` : chaque ligne donne le
   **type** et un **lien vers la fiche**. Les quatre types y sont mélangés.
2. Les sections `## Skills`, `## Agents`, `## Instructions`, `## Prompts`
   contiennent chacune les fiches de leur type, une seule fois par composant.
3. Dans une fiche, relever l'identifiant `type/slug`, les tags, la description,
   les éventuelles compatibilités, les accompagnements et le champ
   **Installation**. Ne pas utiliser un numéro de colonne de l'ancien catalogue.
4. Copier la commande d'installation de la fiche. Les suffixes `.agent.md`,
   `.instructions.md` et `.prompt.md` font partie du chemin installable.
5. Dédupliquer par **identifiant complet**, et suivre les accompagnements avec
   un ensemble d'identifiants déjà visités pour éviter les répétitions.

La description et les champs conditionnels priment sur le tag seul. L'absence de
champ de compatibilité ne garantit pas que tous les environnements fonctionnent.
Une incompatibilité explicite exclut le composant de la sélection pour cette cible.

## Version et reproductibilité

La **version du marketplace** en tête provient du manifeste. La **version du
composant** provient de son frontmatter : ce n'est pas un tag Git installable.
Un checkout de développement peut annoncer une version déjà publiée tout en
contenant des changements supplémentaires. Ne pas en déduire une référence Git.

Pour une sélection épinglée, lire le catalogue depuis une référence Git vérifiée
et l'utiliser pour toutes les commandes ; ne pas appliquer un ancien tag à une
liste lue sur `main`. Voir `installation.md` pour la construction des commandes.
Les tags métier (`testing`, `development`…) ne sont ni des versions Git ni des
sélecteurs d'installation APM.
