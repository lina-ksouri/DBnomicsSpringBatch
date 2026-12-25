---
applyTo: "**/{*Test.java,*Tests.java,*IT.java,*.test.ts,*.test.tsx,*.test.js,*.test.jsx,*.spec.ts,*.spec.tsx,*.spec.js,*.spec.jsx,*.feature,*.robot}"
description: "Every test assertion and Then step must check an observable, meaningful result — bans empty steps and vacuous assertions."
license: MIT
metadata:
  author: Docaposte
  version: "1.0.2"
  tags: "development, testing, quality-assurance"
---

# Anti auto-validation

Une assertion ou un step `Then` doit prouver un résultat **observable**. Une vérification qui passe quoi qu'il arrive ne vérifie rien.

## Interdits

- `expect(x).toBeTruthy()` / `toBeDefined()` / `not.toBeNull()` comme seule assertion d'un test : ne contrôle pas la valeur attendue.
- Assertion sur l'existence d'un objet sans assertion sur son contenu.
- Commentaire `// the system works`, `// OK`, `// ça marche` en guise de vérification.
- Step `Then` vide, ou réduit à un log / `pass` / `assert True`.
- `assert response` sans contrôle du code de statut **et** du corps pertinent.
- Mock vérifié uniquement par « a été appelé » alors que l'argument ou le résultat est ce qui compte.

## Attendu

- Comparer à une **valeur concrète** : `toBe`, `toEqual`, `assertEquals`, table d'exemples Gherkin.
- Vérifier l'effet réellement produit : valeur retournée, état persisté, statut HTTP, message d'erreur exact, contenu du payload.
- Un step `Then` décrit un fait constatable côté utilisateur ou système, pas une intention.
- Le nom du test et l'assertion désignent le même comportement précis.
- Sur les cas d'erreur : asserter le type/message d'erreur attendu, pas seulement « ça lève ».

## Repère

- Si l'assertion passerait encore après avoir cassé la logique testée, elle est vide : la renforcer.
