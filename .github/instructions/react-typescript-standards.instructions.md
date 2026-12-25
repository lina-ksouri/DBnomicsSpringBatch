---
applyTo: "**/*.tsx"
description: "React and TypeScript coding standards: structure, components, hooks, typing, state, data fetching, styling, testing, naming, performance, accessibility."
license: MIT
metadata:
  author: Docaposte
  version: "1.0.3"
  tags: "development, frontend, react, typescript"
---

# Standards React / TypeScript

Cette instruction est la source **canonique** des standards de stack React / TypeScript ;
la référence `generation-code/references/react-typescript.md` s'aligne sur elle (note de
synchronisation : toute évolution part d'ici et se répercute là-bas).

Conventions applicables au code React écrit en TypeScript (strict mode), composants
fonctionnels et hooks. S'adapter au meta-framework du projet (Next.js, Vite, Remix)
sans en présumer un. S'aligner sur la convention existante du dépôt en cas de conflit.

## Structure du projet

- Organisation feature-first : regrouper par domaine, pas par rôle technique.
- Chaque composant dans son propre dossier, avec test et styles co-localisés.
- Utiliser un `index.ts` (barrel) pour des ré-exports propres.
- Code partagé dans les dossiers de niveau `src/` (`hooks/`, `services/`, `types/`,
  `utils/`, `contexts/`), jamais dupliqué entre features.
- Les pages restent minces : elles composent des features, sans logique métier.
- Pas d'imports circulaires entre features.
- Layout de référence : `components/`, `features/`, `hooks/`, `services/`, `types/`,
  `utils/`, `contexts/`, `pages/` (ou `routes/`), `assets/`, `constants/`, `config/`.

## Composants

- Composants fonctionnels uniquement ; pas de composants classe.
- Responsabilité unique : un composant, une préoccupation ; composition plutôt qu'héritage.
- Maintenir les composants sous 150 lignes (viser sous 80).
- Définir systématiquement l'interface de props `{ComponentName}Props`.
- Déstructurer les props dans la signature de la fonction.
- Préférer une déclaration de fonction avec type de retour explicite (`React.JSX.Element`
  ou `ReactNode`, ou laisser l'inférence) ; éviter `React.FC`. Ne pas utiliser le global
  `JSX.Element`, déprécié avec `@types/react` 19.
- React 19 : passer `ref` comme prop directe ; `forwardRef` est déprécié.
- Ordre interne d'un fichier `.tsx` : imports (externes, internes, types, styles),
  définitions de types, constantes, fonction composant (export nommé), styles, export
  par défaut éventuel.
- Pas d'export par défaut de fonction anonyme.
- Pas de fonction inline dans le JSX : extraire les handlers.
- Pas de manipulation directe du DOM (`document.getElementById`).
- Ne pas nommer un composant `index.tsx` : utiliser le vrai nom du composant.

## Hooks

- Respecter les Rules of Hooks : appels au niveau racine, uniquement dans des composants
  ou des hooks ; pas d'appels imbriqués.
- `useState` pour l'état local simple ; `useReducer` pour l'état complexe à transitions
  multiples.
- `useEffect` avec tableau de dépendances explicite, toujours ; nettoyage (cleanup)
  pour abonnements, timers et listeners.
- Pas de tableau de dépendances vide sans justification.
- Pas de `useEffect` pour de l'état dérivé : calculer pendant le rendu.
- Hooks personnalisés pour la logique partagée, nommés `use{Purpose}` (ex. `useAuth`,
  `usePagination`, `useDebounce`).
- `useMemo` / `useCallback` uniquement sur preuve mesurée d'un problème de performance ;
  le React Compiler (stable) mémoïse automatiquement et réduit d'autant le besoin de les
  écrire à la main.

## TypeScript

- Strict mode activé (`strict: true`).
- Pas de `any` : utiliser `unknown` puis affiner.
- Types de retour explicites sur les fonctions et hooks exportés.
- Unions discriminées pour les variantes, plutôt que des flags optionnels.
- Tirer parti des types utilitaires : `Partial`, `Pick`, `Omit`, `Record`, `Required`.
- Préférer des objets `const` ou des unions de littéraux de chaîne aux `enum`.
- Pas d'assertion de type (`as`) sauf nécessité absolue, alors commentée.
- Pas d'assertion non-null (`!`) sauf sûreté prouvée, alors commentée.
- Types / interfaces en PascalCase ; paramètres génériques `T`, `K`, `V` (ou descriptifs
  `TItem`, `TResponse`).

## Gestion d'état

- Hiérarchie, du plus simple au plus complexe : état local (`useState` / `useReducer`),
  puis état remonté via props (3 niveaux max), puis Context, puis librairie externe.
- État local d'abord, toujours.
- Context réservé aux préoccupations transverses (auth, thème, locale, toast), pas pour tout.
- Pas de prop drilling au-delà de 3 niveaux : composition ou context.
- Pas d'état global pour une donnée appartenant à un seul composant.
- Pas d'état pour une valeur dérivable d'un autre état : la calculer.
- Avec un store externe : co-localiser les sélecteurs avec la feature.

## API / récupération de données

- Appels API isolés dans `services/` (partagés ou par feature).
- Les fonctions de service retournent des données typées, jamais la réponse brute.
- Gestion d'erreur dans les services, pas dans les composants.
- États de chargement et d'erreur toujours gérés dans l'UI.
- Pas d'appel `fetch` / `axios` directement dans les composants.
- Pas de réponse API non typée ; pas d'erreur avalée (toujours gérer ou propager).
- Pour le server-state, préférer un cache dédié (TanStack Query, SWR) — cache, revalidation
  et déduplication gérés — plutôt qu'un `useEffect` + `fetch` écrit à la main.

## Styles

- S'adapter à la convention du projet (CSS Modules, Tailwind, styled-components).
- Co-localiser les styles avec les composants.
- Design responsive par défaut (mobile-first).
- Utiliser des design tokens / propriétés CSS personnalisées pour le theming.
- Pas de valeurs en pixels magiques : utiliser l'échelle d'espacement.
- Pas de styles inline sauf valeurs réellement dynamiques.
- Pas de `!important` : refactorer la spécificité.
- Pas de sélecteurs CSS globaux qui fuient entre composants.

## Tests

- Test runner Jest ou Vitest selon la convention du projet ; React Testing Library
  pour les composants ; pas d'Enzyme.
- Fichier de test co-localisé : `{ComponentName}.test.tsx`.
- Tester le comportement utilisateur, pas les détails d'implémentation.
- Priorité des requêtes : `getByRole`, `getByLabelText`, `getByPlaceholderText`,
  `getByText`, `getByTestId` (dernier recours).
- Schéma Arrange-Act-Assert ; tester chemin nominal et états d'erreur.
- Mocker les appels API, pas les hooks internes.
- Couverture minimale de 80 % sur la logique métier et les hooks — mesure déléguée à la
  CI (skill `integration-continue`) ; au moins un test par critère d'acceptation s'il y a
  un ticket.
- Pas de tests sur l'état interne ou les appels de méthode ; pas de snapshot comme
  stratégie principale ; pas de `querySelector` dans les tests.

## Nommage

- Composants en PascalCase (`UserProfile`) ; fichiers composant `{ComponentName}.tsx`.
- Hooks en camelCase préfixés `use` (`useAuth`) ; fichiers `use{Purpose}.ts`.
- Services `{name}Service.ts` ; utils `{name}.ts` ou `{name}Utils.ts`.
- Types `{Name}.ts` ou `{name}.types.ts` ; props `{ComponentName}Props`.
- Dossiers de feature en camelCase.
- Handlers d'événements `handle{Event}` (`handleClick`, `handleSubmit`).
- Booléens préfixés `is` / `has` / `should` (`isLoading`, `hasError`).
- Constantes en UPPER_SNAKE_CASE (`MAX_RETRIES`, `API_BASE_URL`).

## Performance

- Code splitting au niveau route via `React.lazy` + `Suspense`.
- Images correctement dimensionnées, en lazy loading, avec alt text.
- Prop `key` stable et unique sur les listes ; jamais l'index de tableau pour une liste
  dynamique.
- `React.memo`, `useMemo`, `useCallback` uniquement sur preuve de re-renders inutiles ou
  de calculs coûteux mesurés.
- Virtualisation pour les listes de plus de 100 éléments.
- Pas d'optimisation prématurée.

## Accessibilité

Audit complet et remédiation RGAA : skill `rgaa`.

- HTML sémantique (`button`, `nav`, `main`, `section`, `header`, `footer`).
- Alt text sur toutes les images ; labels sur tous les champs de formulaire
  (`htmlFor` ou `aria-label`).
- Éléments interactifs navigables au clavier ; contraste de couleur suffisant.
- Gestion du focus sur les changements de route et l'ouverture de modales.
- Pas de `div` / `span` avec `onClick` sans `role` ni support clavier.
- La couleur n'est jamais le seul vecteur d'information.

## Definition of Done

- Structure feature-first respectée, fichiers co-localisés.
- Composants fonctionnels, typés, sous 150 lignes ; aucun `any`.
- Hooks conformes aux Rules of Hooks, logique partagée extraite en hooks personnalisés.
- Appels API isolés dans les services.
- Tests RTL ajoutés et passants ; couverture ≥ 80 % sur la logique métier et les hooks
  (mesurée par la CI — skill `integration-continue`).
- Accessible et responsive (mobile et desktop).
- Pas de `console.log`, pas de code commenté, pas de TODO résiduels.
