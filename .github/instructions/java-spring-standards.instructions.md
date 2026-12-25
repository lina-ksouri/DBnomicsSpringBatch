---
applyTo: "**/{*.java,pom.xml,build.gradle,build.gradle.kts,settings.gradle,settings.gradle.kts}"
description: Java 21+ / Spring Boot 3.4+ or 4.x coding standards — layered architecture, thin controllers, DTO/mapper boundaries, exception handling ProblemDetail (RFC 9457), naming and Definition of Done.
license: MIT
metadata:
  author: Docaposte
  version: "1.0.2"
  tags: "development, java, spring"
---

# Standards Java / Spring Boot

Cette instruction est la source **canonique** des standards de stack Java / Spring Boot ;
la reference `generation-code/references/java-spring.md` s'aligne sur elle (note de
synchronisation : toute evolution part d'ici et se repercute la-bas).

Stack de reference : Java 21 minimum, 25 (LTS courant) recommande, Spring Boot 3.4+ ou 4.x,
Maven (ou Gradle), PostgreSQL, Spring Web MVC, Spring Validation, Spring Data JPA, Flyway,
JUnit 5, Spring Boot Test, Mockito, AssertJ (transitif de `spring-boot-starter-test` —
bibliotheque d'assertions unique).

## Versions et migration Jakarta

- Java : 21 minimum, 25 (LTS courant) recommande.
- Cibler Spring Boot 3.4+ ou 4.x (base sur Spring Framework 6+, Jakarta EE 9+).
- Politique de version : suivre la derniere LTS Java publiee et une ligne Spring Boot
  encore supportee ; toute montee de version est une decision tracee (DEC-*), pas un
  effet de bord.
- Depuis Jakarta EE 9, tous les imports `javax.*` deviennent `jakarta.*`
  (`javax.persistence` -> `jakarta.persistence`, `javax.validation` ->
  `jakarta.validation`, `javax.servlet` -> `jakarta.servlet`, etc.).
- Aucun import `javax.*` residuel dans le code applicatif.

## Structure de packages (obligatoire)

- Racine des packages : `{racine}.<domain>.<service>` (placeholder) — s'aligner sur la
  convention de racine existante du depot ; a defaut, `fr.docaposte.<domain>.<service>`
- `api/controller/` : endpoints REST uniquement
- `api/dto/` : DTOs Request/Response uniquement
- `api/mapper/` : mappers entite vers DTO uniquement
- `services/` : services metier (validation, orchestration, transactions)
- `repository/` : repositories Spring Data uniquement
- `domain/` : entites JPA et objets de domaine uniquement
- `exception/` : exceptions personnalisees et handler global

## Frontieres interdites

- Pas de logique metier dans les packages `api`
- Pas d'acces repository depuis les controllers
- Pas de DTO dans `domain`
- Pas d'entite retournee par un controller
- Aucune entite exposee dans une reponse d'API

## Controllers (fins par conception)

- Router les requetes, valider l'entree, deleguer aux services
- Retourner uniquement des DTOs (jamais d'entites)
- Utiliser les mappers (ne jamais mapper soi-meme)
- Pas de bloc `try/catch` dans un controller
- Pas de construction manuelle de reponse d'erreur
- Pas d'appel direct a un repository
- Aucune regle metier dans un controller

## Services (lieu de la logique metier)

- Contenir toutes les validations metier
- Seul endroit ou les exceptions metier sont levees
- Orchestrer les appels aux repositories
- Decider quelle exception lever pour chaque regle
- Ne jamais retourner d'entite a la couche controller
- Ne jamais dependre du controller pour valider une regle metier

## Gestion des exceptions

- Exceptions metier levees depuis la couche service uniquement
- Les controllers ne gerent jamais d'exception
- Un seul handler global : `@RestControllerAdvice` dans le package `exception`,
  etendant `ResponseEntityExceptionHandler` (Spring 6 / Spring Boot 3)
- Corps d'erreur normalise sur `ProblemDetail` (RFC 9457, ex-RFC 7807), standard
  depuis Spring Boot 3 : champs `type`, `title`, `status`, `detail`, `instance`
  (proprietes metier ajoutees via `setProperty`) — pas de schema maison
  `timestamp`/`status`/`error`/`message`/`path`
- Activer la production automatique de `ProblemDetail` :
  `spring.mvc.problemdetails.enabled=true`
- Construire le corps via `ProblemDetail.forStatusAndDetail(...)` ou en levant une
  `ErrorResponseException`

## DTO et mapping

- DTOs dans `api/dto` uniquement, nommes `XxxRequest` / `XxxResponse`
- Aucune annotation JPA dans les DTOs
- Mappers dans `api/mapper` uniquement
- Mapping manuel ou MapStruct (si MapStruct, le confiner a `api/mapper`)
- Les entites ne sont jamais exposees dans les reponses d'API

## Injection de dependances

- Injection par constructeur uniquement
- Toutes les dependances : `private final`
- Lombok `@RequiredArgsConstructor` si Lombok est deja present au depot ; sinon
  constructeur explicite
- Injection par champ interdite (`@Autowired` sur un champ interdit)

## Conventions de nommage

- Controllers : `XxxController`
- Services : `XxxService` — interface seulement si au moins 2 implementations ou une
  frontiere de module, sinon classe directe ; `XxxServiceImpl` si interface
- Repositories : `XxxRepository`
- DTOs : `XxxRequest`, `XxxResponse`
- Mappers : `XxxMapper`
- Exceptions : `XxxNotFoundException`, `XxxValidationException`, `XxxConflictException`
- Classes : PascalCase, basees sur un nom
- Methodes : camelCase, basees sur un verbe (`findById`, `createOrder`, `validateInput`)
- Constantes : UPPER_SNAKE_CASE
- Packages : minuscules

## Validation

- Bean Validation (`jakarta.validation`) sur les DTOs Request
- Erreurs de validation gerees globalement
- Aucune logique de validation dans les controllers

## Qualite de code

- Pas de nombres magiques ni de chaines codees en dur
- Pas de code mort ni de code commente
- Methodes sous 30 lignes (plus court de preference)
- Classes sous 200 lignes (plus court de preference)
- Maximum 3 parametres par methode (objet dedie au-dela)
- Privilegier l'immutabilite (champs `final`, collections non modifiables)
- Une seule classe publique par fichier

## Documentation

- Javadoc sur toutes les methodes publiques des classes publiques
- Pas de Javadoc sur les getters/setters evidents
- Commenter le POURQUOI, jamais le QUOI
- README par module si la mise en place est non triviale

## Definition of Done

- Structure de packages obligatoire respectee
- Aucune logique metier ni gestion d'exception dans les controllers
- Exceptions levees depuis les services, gerees globalement
- DTOs et mappers utilises, aucune entite exposee
- Tests ajoutes, passants et conformes aux regles Spring Boot
- Code reduit, focalise et relisable
- Couverture minimale de 80 % sur la logique metier — mesure deleguee a la
  CI (skill `integration-continue`)
