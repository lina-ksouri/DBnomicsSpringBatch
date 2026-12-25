# Installer la sélection et démarrer

## Commandes

Copier le chemin depuis le champ **Installation** de chaque fiche. Ajouter
`--target claude`, `--target copilot` ou `--target opencode` selon la cible
confirmée. Pour plusieurs cibles compatibles, vérifier `apm install --help` :
APM 0.30 utilise `--target claude,copilot` ; répéter le flag ne garde que la dernière.
Ces ajouts sont autorisés ; ne pas réécrire le propriétaire, le dépôt ou le chemin.

Pour une installation reproductible, utiliser une **référence Git vérifiée**
commune, après avoir lu le catalogue de cette référence. Ajouter `#<référence>`
à la fin de l'argument dépôt/sous-chemin, avant `--target`. Mettre cet argument
entre guillemets. Ne pas confondre version d'un composant et release du dépôt.
Les versions `vX.Y.Z` des exemples sont des placeholders, pas des tags vérifiés.

Conserver `apm.yml` et `apm.lock.yaml` dans le **projet consommateur** pour partager
les résolutions. Les tags métier servent à choisir les composants ; ils ne
remplacent pas les commandes à la carte par une hypothétique installation par tag.

Le bloc final comprend uniquement les composants conseillés restant à installer.
La skill ne l'exécute pas. APM doit déjà être disponible ; sinon orienter vers
[sa documentation](https://microsoft.github.io/apm/).

## Après installation

- Vérifier que les composants sont présents pour la cible choisie.
- Ouvrir une nouvelle conversation dans l'environnement agent pour charger le
  nouveau contexte. Proposer une première demande adaptée au besoin exprimé.
- Pour découvrir d'autres composants, ouvrir `catalogue.md` à côté de cette
  référence, ou demander une exploration par tags/types à `mise-en-route`.

## Si l'installation échoue

Lire le message avant de proposer de relancer :

| Symptôme | Piste utile |
|----------|-------------|
| Timeout ou coupure passagère | Réessayer une fois ; si cela persiste, vérifier l'accès réseau |
| Proxy requis/refus de connexion | Vérifier `HTTP_PROXY` et `HTTPS_PROXY` avec les valeurs fournies par l'équipe |
| Authentification refusée / dépôt privé inaccessible | Vérifier les accès configurés ; pas de secret dans la conversation ou la commande affichée |
| Quota GitHub épuisé | Attendre le rétablissement du quota ; une relance immédiate ne le corrige pas |
| Chemin trop long Windows, CLI APM cassée, autre erreur persistante | Consulter le guide de dépannage avec le message exact |

## Liens

- [Marketplace ilex-market](https://github.com/DocaposteInno/ilex-market)
- [Guide de dépannage](https://github.com/DocaposteInno/ilex-market/blob/main/docs/depannage-apm.md)
- [Manuel d'installation](https://github.com/DocaposteInno/ilex-market/blob/main/docs/manuel-installation-utilisation.md)

Ces pages peuvent nécessiter un accès réseau et des droits GitHub. Le catalogue
embarqué reste consultable hors ligne. Aucune liste d'autres marketplaces
« reconnus par ILEX » n'est établie ici : ne pas en inventer une.
