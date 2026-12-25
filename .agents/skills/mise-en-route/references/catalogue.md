# Catalogue ilex-market

> **Fichier généré par `tools/gen_catalog.py` — NE PAS ÉDITER À LA MAIN.**
> Modifiez les frontmatters sous `.apm/` puis lancez `python tools/gen_catalog.py`.
> Les copies publique et embarquée sont vérifiées en CI.

Source : [DocaposteInno/ilex-market](https://github.com/DocaposteInno/ilex-market) · version déclarée du marketplace : **0.6.0**.

Ce catalogue est un instantané du contenu distribué. La version du manifeste ne prouve pas l'existence d'un tag Git : un checkout peut inclure des changements non publiés. Les commandes ci-dessous sont sans épinglage. Pour une équipe, choisir une référence Git existante commune et conserver le lockfile consommateur.

Les tags servent à découvrir les composants. Lire ensuite leur fiche : description, compatibilité et accompagnements précisent quand les recommander. Un accompagnement déclaré n'est pas une dépendance résolue automatiquement par APM.

## Sommaire

- [Index par tag](#index-par-tag)
- [Skills](#skills)
- [Agents](#agents)
- [Instructions](#instructions)
- [Prompts](#prompts)

## Index par tag

[accessibility](#tag-accessibility) · [agile](#tag-agile) · [ansible](#tag-ansible) · [architecture](#tag-architecture) · [aria](#tag-aria) · [atlassian](#tag-atlassian) · [authoring](#tag-authoring) · [automation](#tag-automation) · [bid-management](#tag-bid-management) · [bugfix](#tag-bugfix) · [business-analysis](#tag-business-analysis) · [ci-cd](#tag-ci-cd) · [code-generation](#tag-code-generation) · [code-review](#tag-code-review) · [development](#tag-development) · [devops](#tag-devops) · [documentation](#tag-documentation) · [evolution](#tag-evolution) · [feature-pipeline](#tag-feature-pipeline) · [frontend](#tag-frontend) · [governance](#tag-governance) · [iac](#tag-iac) · [implementation](#tag-implementation) · [java](#tag-java) · [jira](#tag-jira) · [kubernetes](#tag-kubernetes) · [maintenance](#tag-maintenance) · [marketplace](#tag-marketplace) · [onboarding](#tag-onboarding) · [orchestration](#tag-orchestration) · [pre-sales](#tag-pre-sales) · [product-backlog](#tag-product-backlog) · [product-ownership](#tag-product-ownership) · [project-tracking](#tag-project-tracking) · [quality](#tag-quality) · [quality-assurance](#tag-quality-assurance) · [react](#tag-react) · [read-only](#tag-read-only) · [requirements](#tag-requirements) · [research](#tag-research) · [reverse-engineering](#tag-reverse-engineering) · [rfp](#tag-rfp) · [rgaa](#tag-rgaa) · [scm](#tag-scm) · [sdlc](#tag-sdlc) · [security](#tag-security) · [spring](#tag-spring) · [test-management](#tag-test-management) · [testing](#tag-testing) · [tma](#tag-tma) · [troubleshooting](#tag-troubleshooting) · [typescript](#tag-typescript) · [wcag](#tag-wcag)

<a id="tag-accessibility"></a>
### accessibility

| Type | Composant |
| --- | --- |
| Skill | [rgaa](#skills-rgaa) |

<a id="tag-agile"></a>
### agile

| Type | Composant |
| --- | --- |
| Skill | [backlog-produit](#skills-backlog-produit) |

<a id="tag-ansible"></a>
### ansible

| Type | Composant |
| --- | --- |
| Skill | [ansible](#skills-ansible) |

<a id="tag-architecture"></a>
### architecture

| Type | Composant |
| --- | --- |
| Skill | [recherche-approfondie](#skills-recherche-approfondie) |
| Skill | [retro-documentation](#skills-retro-documentation) |
| Skill | [revue-architecture-vsa](#skills-revue-architecture-vsa) |

<a id="tag-aria"></a>
### aria

| Type | Composant |
| --- | --- |
| Skill | [rgaa](#skills-rgaa) |

<a id="tag-atlassian"></a>
### atlassian

| Type | Composant |
| --- | --- |
| Skill | [confluence](#skills-confluence) |
| Skill | [jira](#skills-jira) |

<a id="tag-authoring"></a>
### authoring

| Type | Composant |
| --- | --- |
| Skill | [gestion-skills](#skills-gestion-skills) |
| Skill | [recherche-skills-existantes](#skills-recherche-skills-existantes) |

<a id="tag-automation"></a>
### automation

| Type | Composant |
| --- | --- |
| Skill | [automatisation-tests](#skills-automatisation-tests) |

<a id="tag-bid-management"></a>
### bid-management

| Type | Composant |
| --- | --- |
| Skill | [avant-vente](#skills-avant-vente) |

<a id="tag-bugfix"></a>
### bugfix

| Type | Composant |
| --- | --- |
| Skill | [tma-correction](#skills-tma-correction) |

<a id="tag-business-analysis"></a>
### business-analysis

| Type | Composant |
| --- | --- |
| Skill | [cadrage-fonctionnel](#skills-cadrage-fonctionnel) |
| Skill | [expression-besoin](#skills-expression-besoin) |
| Prompt | [run-functional-framing](#prompts-run-functional-framing) |

<a id="tag-ci-cd"></a>
### ci-cd

| Type | Composant |
| --- | --- |
| Skill | [pipeline-ci-cd](#skills-pipeline-ci-cd) |

<a id="tag-code-generation"></a>
### code-generation

| Type | Composant |
| --- | --- |
| Skill | [generation-code](#skills-generation-code) |
| Agent | [developer](#agents-developer) |

<a id="tag-code-review"></a>
### code-review

| Type | Composant |
| --- | --- |
| Skill | [revue-architecture-vsa](#skills-revue-architecture-vsa) |
| Skill | [revue-code](#skills-revue-code) |
| Agent | [code-reviewer](#agents-code-reviewer) |

<a id="tag-development"></a>
### development

| Type | Composant |
| --- | --- |
| Skill | [generation-code](#skills-generation-code) |
| Agent | [developer](#agents-developer) |
| Instruction | [anti-auto-validation](#instructions-anti-auto-validation) |
| Instruction | [java-spring-standards](#instructions-java-spring-standards) |
| Instruction | [react-typescript-standards](#instructions-react-typescript-standards) |

<a id="tag-devops"></a>
### devops

| Type | Composant |
| --- | --- |
| Skill | [ansible](#skills-ansible) |
| Skill | [gitlab](#skills-gitlab) |
| Skill | [integration-continue](#skills-integration-continue) |
| Skill | [kubernetes](#skills-kubernetes) |
| Skill | [pipeline-ci-cd](#skills-pipeline-ci-cd) |

<a id="tag-documentation"></a>
### documentation

| Type | Composant |
| --- | --- |
| Skill | [confluence](#skills-confluence) |
| Skill | [recherche-approfondie](#skills-recherche-approfondie) |
| Skill | [retro-documentation](#skills-retro-documentation) |
| Agent | [recherche-web](#agents-recherche-web) |
| Agent | [relais-recherche](#agents-relais-recherche) |

<a id="tag-evolution"></a>
### evolution

| Type | Composant |
| --- | --- |
| Skill | [tma-evolution](#skills-tma-evolution) |

<a id="tag-feature-pipeline"></a>
### feature-pipeline

| Type | Composant |
| --- | --- |
| Agent | [developer](#agents-developer) |
| Agent | [orchestrator](#agents-orchestrator) |
| Agent | [qa-engineer](#agents-qa-engineer) |

<a id="tag-frontend"></a>
### frontend

| Type | Composant |
| --- | --- |
| Skill | [rgaa](#skills-rgaa) |
| Instruction | [react-typescript-standards](#instructions-react-typescript-standards) |

<a id="tag-governance"></a>
### governance

| Type | Composant |
| --- | --- |
| Skill | [gestion-skills](#skills-gestion-skills) |
| Skill | [recherche-skills-existantes](#skills-recherche-skills-existantes) |

<a id="tag-iac"></a>
### iac

| Type | Composant |
| --- | --- |
| Skill | [ansible](#skills-ansible) |
| Skill | [kubernetes](#skills-kubernetes) |

<a id="tag-implementation"></a>
### implementation

| Type | Composant |
| --- | --- |
| Agent | [developer](#agents-developer) |

<a id="tag-java"></a>
### java

| Type | Composant |
| --- | --- |
| Instruction | [java-spring-standards](#instructions-java-spring-standards) |

<a id="tag-jira"></a>
### jira

| Type | Composant |
| --- | --- |
| Skill | [tma-correction](#skills-tma-correction) |
| Skill | [tma-evolution](#skills-tma-evolution) |

<a id="tag-kubernetes"></a>
### kubernetes

| Type | Composant |
| --- | --- |
| Skill | [kubernetes](#skills-kubernetes) |

<a id="tag-maintenance"></a>
### maintenance

| Type | Composant |
| --- | --- |
| Skill | [diagnostic-technique](#skills-diagnostic-technique) |
| Skill | [tma-correction](#skills-tma-correction) |
| Skill | [tma-evolution](#skills-tma-evolution) |

<a id="tag-marketplace"></a>
### marketplace

| Type | Composant |
| --- | --- |
| Skill | [mise-en-route](#skills-mise-en-route) |

<a id="tag-onboarding"></a>
### onboarding

| Type | Composant |
| --- | --- |
| Skill | [mise-en-route](#skills-mise-en-route) |

<a id="tag-orchestration"></a>
### orchestration

| Type | Composant |
| --- | --- |
| Agent | [orchestrator](#agents-orchestrator) |

<a id="tag-pre-sales"></a>
### pre-sales

| Type | Composant |
| --- | --- |
| Skill | [avant-vente](#skills-avant-vente) |

<a id="tag-product-backlog"></a>
### product-backlog

| Type | Composant |
| --- | --- |
| Skill | [backlog-produit](#skills-backlog-produit) |

<a id="tag-product-ownership"></a>
### product-ownership

| Type | Composant |
| --- | --- |
| Skill | [backlog-produit](#skills-backlog-produit) |

<a id="tag-project-tracking"></a>
### project-tracking

| Type | Composant |
| --- | --- |
| Skill | [jira](#skills-jira) |

<a id="tag-quality"></a>
### quality

| Type | Composant |
| --- | --- |
| Skill | [revue-architecture-vsa](#skills-revue-architecture-vsa) |
| Skill | [revue-code](#skills-revue-code) |
| Agent | [code-reviewer](#agents-code-reviewer) |

<a id="tag-quality-assurance"></a>
### quality-assurance

| Type | Composant |
| --- | --- |
| Skill | [automatisation-tests](#skills-automatisation-tests) |
| Skill | [conception-tests](#skills-conception-tests) |
| Skill | [diagnostic-technique](#skills-diagnostic-technique) |
| Skill | [integration-continue](#skills-integration-continue) |
| Skill | [plan-de-test](#skills-plan-de-test) |
| Agent | [qa-engineer](#agents-qa-engineer) |
| Instruction | [anti-auto-validation](#instructions-anti-auto-validation) |

<a id="tag-react"></a>
### react

| Type | Composant |
| --- | --- |
| Instruction | [react-typescript-standards](#instructions-react-typescript-standards) |

<a id="tag-read-only"></a>
### read-only

| Type | Composant |
| --- | --- |
| Agent | [code-reviewer](#agents-code-reviewer) |

<a id="tag-requirements"></a>
### requirements

| Type | Composant |
| --- | --- |
| Skill | [cadrage-fonctionnel](#skills-cadrage-fonctionnel) |
| Skill | [expression-besoin](#skills-expression-besoin) |
| Prompt | [run-functional-framing](#prompts-run-functional-framing) |

<a id="tag-research"></a>
### research

| Type | Composant |
| --- | --- |
| Skill | [recherche-approfondie](#skills-recherche-approfondie) |
| Skill | [recherche-skills-existantes](#skills-recherche-skills-existantes) |
| Agent | [recherche-web](#agents-recherche-web) |
| Agent | [relais-recherche](#agents-relais-recherche) |

<a id="tag-reverse-engineering"></a>
### reverse-engineering

| Type | Composant |
| --- | --- |
| Skill | [retro-documentation](#skills-retro-documentation) |

<a id="tag-rfp"></a>
### rfp

| Type | Composant |
| --- | --- |
| Skill | [avant-vente](#skills-avant-vente) |

<a id="tag-rgaa"></a>
### rgaa

| Type | Composant |
| --- | --- |
| Skill | [rgaa](#skills-rgaa) |

<a id="tag-scm"></a>
### scm

| Type | Composant |
| --- | --- |
| Skill | [gitlab](#skills-gitlab) |

<a id="tag-sdlc"></a>
### sdlc

| Type | Composant |
| --- | --- |
| Skill | [automatisation-tests](#skills-automatisation-tests) |
| Skill | [backlog-produit](#skills-backlog-produit) |
| Skill | [cadrage-fonctionnel](#skills-cadrage-fonctionnel) |
| Skill | [conception-tests](#skills-conception-tests) |
| Skill | [diagnostic-technique](#skills-diagnostic-technique) |
| Skill | [expression-besoin](#skills-expression-besoin) |
| Skill | [generation-code](#skills-generation-code) |
| Skill | [plan-de-test](#skills-plan-de-test) |
| Skill | [retro-documentation](#skills-retro-documentation) |
| Skill | [revue-code](#skills-revue-code) |
| Skill | [tma-correction](#skills-tma-correction) |
| Skill | [tma-evolution](#skills-tma-evolution) |
| Agent | [developer](#agents-developer) |
| Agent | [orchestrator](#agents-orchestrator) |
| Prompt | [run-functional-framing](#prompts-run-functional-framing) |

<a id="tag-security"></a>
### security

| Type | Composant |
| --- | --- |
| Agent | [code-reviewer](#agents-code-reviewer) |

<a id="tag-spring"></a>
### spring

| Type | Composant |
| --- | --- |
| Instruction | [java-spring-standards](#instructions-java-spring-standards) |

<a id="tag-test-management"></a>
### test-management

| Type | Composant |
| --- | --- |
| Skill | [plan-de-test](#skills-plan-de-test) |

<a id="tag-testing"></a>
### testing

| Type | Composant |
| --- | --- |
| Skill | [automatisation-tests](#skills-automatisation-tests) |
| Skill | [conception-tests](#skills-conception-tests) |
| Skill | [plan-de-test](#skills-plan-de-test) |
| Agent | [qa-engineer](#agents-qa-engineer) |
| Instruction | [anti-auto-validation](#instructions-anti-auto-validation) |

<a id="tag-tma"></a>
### tma

| Type | Composant |
| --- | --- |
| Skill | [tma-correction](#skills-tma-correction) |
| Skill | [tma-evolution](#skills-tma-evolution) |

<a id="tag-troubleshooting"></a>
### troubleshooting

| Type | Composant |
| --- | --- |
| Skill | [diagnostic-technique](#skills-diagnostic-technique) |

<a id="tag-typescript"></a>
### typescript

| Type | Composant |
| --- | --- |
| Instruction | [react-typescript-standards](#instructions-react-typescript-standards) |

<a id="tag-wcag"></a>
### wcag

| Type | Composant |
| --- | --- |
| Skill | [rgaa](#skills-rgaa) |

## Skills

<a id="skills-ansible"></a>
### ansible

- Identifiant : `skills/ansible` · Type : Skill
- Tags : [ansible](#tag-ansible), [devops](#tag-devops), [iac](#tag-iac)
- Version du composant : 1.0.0

**Description (EN)** : Detects Ansible content from repository files (`ansible.cfg`, playbooks, roles, inventories, `requirements.yml`, Molecule scenarios), then audits it and generates a safe CI/CD workflow for GitHub Actions, GitLab CI or Jenkins: yamllint, ansible-lint, syntax-check, Molecule tests, a `--check --diff` dry run, then a manually approved run scoped per environment. Use when the user wants to bootstrap an Ansible pipeline, audit roles and playbooks (idempotence, secrets, Vault, privilege escalation) or add gated deployment stages — FR: "génère le pipeline Ansible", "audite mes playbooks", "ajoute un dry-run --check dans la CI". DO NOT USE WHEN the request is provisioning cloud resources and state (use terraform), a generic application CI/CD pipeline (use pipeline-ci-cd), or executing a playbook against real hosts (this skill never does).

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/ansible`

<a id="skills-automatisation-tests"></a>
### automatisation-tests

- Identifiant : `skills/automatisation-tests` · Type : Skill
- Tags : [automation](#tag-automation), [quality-assurance](#tag-quality-assurance), [sdlc](#tag-sdlc), [testing](#tag-testing)
- Version du composant : 1.0.0

**Description (EN)** : Implements designed test scenarios against a real application, turning validated Gherkin .feature files and their stub .robot derivatives into an executable automated suite — locators, page objects or resource files, fixtures and credentials. The runner is the project's choice, asked on first use and recorded as a decision: Playwright Test (TypeScript) or Robot Framework (Browser library by default). One cross-runner doctrine: user-facing locators first, test ids as fallback, CSS/XPath discouraged; secrets via env variables, storage state git-ignored; incremental typed build; no permanent expected-FAIL artifacts. Triggers FR: « automatise ces scénarios », « implémente les steps / keywords », « automatisation E2E » — whichever runner is named. DO NOT USE WHEN the scenarios still have to be designed from acceptance criteria (conception-tests, whichever runner is named), the work is production code and its unit tests (generation-code), or an existing suite only needs wiring into CI (integration-continue).

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/automatisation-tests`

<a id="skills-avant-vente"></a>
### avant-vente

- Identifiant : `skills/avant-vente` · Type : Skill
- Tags : [bid-management](#tag-bid-management), [pre-sales](#tag-pre-sales), [rfp](#tag-rfp)

**Description (EN)** : Guides pre-sales teams through the bid response lifecycle for software engineering RFPs (appels d'offres) — acting as an experienced Bid Manager, Architect and Pre-Sales Lead. Covers the mandatory workflow: strategic referential, SWOT, win strategy, Go/No-Go decision, response planning, RFP analysis, offer construction, technical memo drafting, quality control and executive review. Produces deliverables such as SWOT, Go/No-Go decision, response plan, planning, requirements matrix, win strategy, technical memo, risk register, KPIs and executive summary. Triggers FR: "répondre à un appel d'offres", "avant-vente", "faut-il répondre à cet AO", "go/no-go", "mémoire technique", "stratégie de réponse", "planifier une réponse AO", "SWOT de l'appel d'offres". DO NOT USE WHEN the user wants to create, install or manage skills (that is gestion-skills), asks generic project management questions unrelated to a bid/RFP, or wants post-sales delivery/project execution once the contract is already won.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/avant-vente`

<a id="skills-backlog-produit"></a>
### backlog-produit

- Identifiant : `skills/backlog-produit` · Type : Skill
- Tags : [agile](#tag-agile), [product-backlog](#tag-product-backlog), [product-ownership](#tag-product-ownership), [sdlc](#tag-sdlc)
- Version du composant : 1.0.0

**Description (EN)** : Turns a validated functional specification (SFG) into a structured, traceable product backlog. Method-driven (Jeff Patton story mapping, Connextra + 3C user stories, INVEST, MoSCoW/DSDM), zero invention. Run the full journey OR any single artifact. Triggers FR: "construire / structurer le backlog", "de la SFG au backlog", "regroupe en epics", "détaille les features", "écris les user stories / critères d'acceptation", "priorise le backlog", "quel est le MVP / périmètre de la V1" — even without the word "backlog". DO NOT USE WHEN the work is upstream framing (objectives, personas, use cases, feature map, SFG), is raw ticket or brief material without acceptance criteria (expression-besoin), or downstream of the backlog (code, tests, pushing tickets to a tracker).

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/backlog-produit`

<a id="skills-cadrage-fonctionnel"></a>
### cadrage-fonctionnel

- Identifiant : `skills/cadrage-fonctionnel` · Type : Skill
- Tags : [business-analysis](#tag-business-analysis), [requirements](#tag-requirements), [sdlc](#tag-sdlc)
- Version du composant : 2.0.0

**Description (EN)** : Frames a software project ("cadrage fonctionnel"): from need or cahier des charges (CDC) to a traceable Spécification Fonctionnelle Générale (SFG). Method: Cockburn use cases, ISO/IEC/IEEE 29148, EARS; zero invention. Run the full journey OR any single artifact. Triggers FR: "cadrer / scoper le projet", "du besoin à la SFG", "définis les objectifs", "parties prenantes / personas", "écris les cas d'usage", "périmètre / feature map", "règles de gestion", "exigences non-fonctionnelles", "génère la SFG" — even without the word "cadrage". DO NOT USE WHEN the work is downstream of the SFG (sprint backlog, user stories, code, tests) or is raw, unassessed need capture (→ expression-besoin first).

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/cadrage-fonctionnel`

<a id="skills-conception-tests"></a>
### conception-tests

- Identifiant : `skills/conception-tests` · Type : Skill
- Tags : [quality-assurance](#tag-quality-assurance), [sdlc](#tag-sdlc), [testing](#tag-testing)
- Version du composant : 1.0.0

**Description (EN)** : Turns validated user stories and acceptance criteria into a coverage map then executable test cases. Method: ISO/IEC/IEEE 29119, ISTQB, BDD/Gherkin, falsifiability; zero invention. Run the full journey OR a single artifact. Triggers FR: "matrice de couverture", "qu'est-ce qui n'est pas testé", "conçois les tests", "génère les cas de test / scénarios Gherkin / tests Robot", "couvre les critères d'acceptation" — even without the word "test". DO NOT USE WHEN the work is upstream (writing the user stories / acceptance criteria — that is backlog), is unit-test generation of production code (generation-code), is test planning (levels, entry/exit criteria, schedule — that is plan-de-test), or downstream — implementing the scenarios against a real application, whichever runner is named (automatisation-tests), or running them in a pipeline.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/conception-tests`

<a id="skills-confluence"></a>
### confluence

- Identifiant : `skills/confluence` · Type : Skill
- Tags : [atlassian](#tag-atlassian), [documentation](#tag-documentation)
- Version du composant : 1.2.0
- Compatibilité : Requires Python 3.8+, Node.js with npm, and network access to the npm registry. Runs on Linux, macOS and Windows — no bash needed.

**Description (EN)** : Interact with Confluence from the command line using confluence-cli — read, search, create, update and delete pages, manage attachments, comments, page properties and export page trees. Use when the user wants to work with Confluence pages, spaces or wiki documentation, or mentions a Confluence page ID or space key, even if they don't explicitly say "Confluence CLI". DO NOT USE WHEN the user means Jira tickets or GitLab — use the jira or gitlab skill instead.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/confluence`

<a id="skills-diagnostic-technique"></a>
### diagnostic-technique

- Identifiant : `skills/diagnostic-technique` · Type : Skill
- Tags : [maintenance](#tag-maintenance), [quality-assurance](#tag-quality-assurance), [sdlc](#tag-sdlc), [troubleshooting](#tag-troubleshooting)
- Version du composant : 1.0.0

**Description (EN)** : Conducts evidence-based technical troubleshooting through competing hypotheses, discriminating tests, falsification criteria and tunnel-vision prevention. Stack- and domain-agnostic — debugging, incidents, integrations, protocols, networks, infrastructure, logs. Triggers FR: "aide-moi à débugger", "plusieurs tentatives ont échoué", "ça ne marche toujours pas", "analyse ces logs", "diagnostique ce problème d'intégration / réseau", "on tourne en rond sur ce bug" — even without naming a method. DO NOT USE WHEN the defect is a tracked maintenance ticket on an existing application, to be reproduced, root-caused and fixed on a fix/* branch (tma-correction) — this skill is the bare investigation, with no ticket, branch or fix to deliver; when new code must be written with no prior failure to explain, or the root cause is established and only the fix remains (generation-code); or when a supplied change set must be reviewed against the quality grid (revue-code) or accessibility criteria only (rgaa).

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/diagnostic-technique`

<a id="skills-expression-besoin"></a>
### expression-besoin

- Identifiant : `skills/expression-besoin` · Type : Skill
- Tags : [business-analysis](#tag-business-analysis), [requirements](#tag-requirements), [sdlc](#tag-sdlc)
- Version du composant : 1.0.0

**Description (EN)** : Captures and structures a software need from raw material (a cahier des charges / CDC, a brief, or nothing) into a sourced, traceable expression of need ready for functional framing. Method-driven (ISO/IEC/IEEE 29148, BABOK elicitation, Volere fit criteria, Cockburn macro use cases, EARS), zero invention. Run the full journey OR any single artifact. Triggers FR: "exprime le besoin", "évalue ce CDC / cette spec", "définis la vision", "décris la solution cible", "matrice de traçabilité", "analyse ce ticket / cette demande" — even without the word "besoin". DO NOT USE WHEN the material is already a validated need and the work is functional framing (objectives, personas, use cases, SFG) or downstream (backlog, code, tests), when the ticket only needs fetching or updating in Jira (jira), or when it already carries acceptance criteria to split into user stories (backlog-produit), or when the ticket must be implemented on an existing application (tma-evolution / tma-correction).

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/expression-besoin`

<a id="skills-generation-code"></a>
### generation-code

- Identifiant : `skills/generation-code` · Type : Skill
- Tags : [code-generation](#tag-code-generation), [development](#tag-development), [sdlc](#tag-sdlc)
- Version du composant : 1.0.0

**Description (EN)** : Turns a validated user story or a functional/technical analysis into scoped production code AND its co-located tests. Non-interactive, scope never widened, self-validated. Method: layered architecture, DDD tactical patterns, SOLID/Clean Code, test pyramid, falsifiable assertions. Run the full flow OR a single artifact. Triggers FR: "implémente cette US", "génère le code Java/Spring", "développe le composant React", "écris les tests unitaires", "code cette fonctionnalité" — even without the word "code". DO NOT USE WHEN the work is upstream (writing the user stories / acceptance criteria — that is backlog) or is acceptance-test design (Gherkin/Robot from criteria) or code review.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/generation-code`

<a id="skills-gestion-skills"></a>
### gestion-skills

- Identifiant : `skills/gestion-skills` · Type : Skill
- Tags : [authoring](#tag-authoring), [governance](#tag-governance)
- Version du composant : 1.4.0

**Description (EN)** : Creates original Agent Skills with a search-first, evals-first protocol (catalogue then trusted external sources, before writing anything new); governs source-level changes to ilex-market skills in author repositories or via fork, local override, or post-install harness overlay; uninstalls consumer-installed skills; initializes and updates the APM policy (source and MCP allowlist). Triggers FR: "créer une skill", "existe-t-il déjà une skill pour…", "chercher une skill", "modifier les sources d'une skill", "choisir entre fork, override ou overlay", "désinstaller une skill", "initialiser / mettre à jour la policy APM", "liste blanche APM", "autoriser une source ou un serveur MCP". DO NOT USE WHEN the user simply uses a skill or edits the documents it produces, wants advice on which skills to install for their profile (that is mise-en-route), or asks only to run APM commands (install, update, audit) outside any authoring, policy or uninstall workflow (that is the apm CLI).

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/gestion-skills`

<a id="skills-gitlab"></a>
### gitlab

- Identifiant : `skills/gitlab` · Type : Skill
- Tags : [devops](#tag-devops), [scm](#tag-scm)
- Version du composant : 1.2.0
- Compatibilité : Requires Python 3.8+ and network access to the glab releases. Runs on Linux, macOS and Windows (x86_64/arm64) — no bash, curl or tar needed.

**Description (EN)** : Interact with GitLab from the command line using glab — manage merge requests, issues, CI/CD pipelines, releases, CI/CD variables and repos, plus raw API calls. Use when the user wants to work with GitLab MRs, issues, pipelines or releases, even if they don't explicitly say "glab". DO NOT USE WHEN the user means Jira tickets — use the jira skill instead.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/gitlab`

<a id="skills-integration-continue"></a>
### integration-continue

- Identifiant : `skills/integration-continue` · Type : Skill
- Tags : [devops](#tag-devops), [quality-assurance](#tag-quality-assurance)
- Version du composant : 1.0.0

**Description (EN)** : Creates or adapts a CI pipeline for any application, whatever the language, framework or CI provider, with six ordered controls: dependency deprecations, CVE scanning, static analysis (non-blocking), unit tests, functional tests, and a global quality gate (SonarQube-compatible). Use when the user wants to set up, generate, bootstrap or improve continuous integration for the current repository — FR: "mets en place / génère la CI", "ajoute un pipeline", "ajoute un check CVE / qualité / tests" — even without the word "CI". DO NOT USE WHEN the request is about continuous deployment (CD/release), running an already-defined pipeline (use the gitlab skill instead), a single unrelated tool with no CI intent, or writing the automated test suite itself (automatisation-tests) — this skill wires an existing suite in.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/integration-continue`

<a id="skills-jira"></a>
### jira

- Identifiant : `skills/jira` · Type : Skill
- Tags : [atlassian](#tag-atlassian), [project-tracking](#tag-project-tracking)
- Version du composant : 1.2.0
- Compatibilité : Requires Python 3.8+ and network access to the jira-cli releases. Runs on Linux, macOS and Windows (x86_64/arm64) — no bash, curl, tar or jq needed. Upstream rates Windows support as partial; the open defects are confined to the interactive TUI, which this skill never uses (always --plain).

**Description (EN)** : Interact with Jira from the command line using jira-cli — create, list, view and edit issues, transition statuses, manage sprints and add comments. Use when the user wants to work with Jira tickets, issues, boards or sprints, or mentions a Jira key such as "MON-123", even if they don't explicitly say "Jira CLI". DO NOT USE WHEN the user means GitLab issues — use the gitlab skill instead — GitHub issues are out of scope here — nor when a fetched ticket's content must be analysed into requirements (expression-besoin), nor when the ticket must be treated end to end on an existing application — evolution (tma-evolution) or defect (tma-correction): this skill fetches and updates tickets, it does not implement them.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/jira`

<a id="skills-kubernetes"></a>
### kubernetes

- Identifiant : `skills/kubernetes` · Type : Skill
- Tags : [devops](#tag-devops), [iac](#tag-iac), [kubernetes](#tag-kubernetes)
- Version du composant : 1.0.0

**Description (EN)** : Analyses a software project from repository signals (language, Dockerfile, Compose, ports, health endpoints, env vars, external dependencies, existing manifests, Helm or Kustomize, CI) and generates secure, maintainable Kubernetes resources: Deployment, Service, ConfigMap, Ingress, probes, resources, restrictive securityContext, NetworkPolicy, HPA, PDB, with Kustomize overlays or a Helm chart only when justified. Validates statically and with kubeconform/kube-linter/dry-run when available, and never deploys. Use when the user wants to write or audit Kubernetes manifests, or harden an existing deployment — FR: "génère les manifests Kubernetes", "mets mon appli sur K8s", "audite mon chart Helm", "ajoute les probes et la sécurité du pod". DO NOT USE WHEN the request is a CI/CD pipeline (use pipeline-ci-cd), configuring servers or installing a cluster on VMs (use ansible), provisioning cloud clusters and state (Terraform), or running kubectl/helm against a real cluster (this skill never does).

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/kubernetes`

<a id="skills-mise-en-route"></a>
### mise-en-route

- Identifiant : `skills/mise-en-route` · Type : Skill
- Tags : [marketplace](#tag-marketplace), [onboarding](#tag-onboarding)
- Version du composant : 1.1.0

**Description (EN)** : Recommends ilex-market skills, agents, instructions and prompts for a user's role, project and agent environment. Reads the bundled generated catalogue, explores tags, checks compatibility and companion components, and supplies installation commands without executing them. Use when the user is starting with the marketplace, choosing components or exploring what else fits their project. Triggers FR: "par où commencer", "quels skills ou agents installer", "que proposes-tu pour mon profil", "montre le catalogue", "quels composants pour les tests", "mise en route du market". DO NOT USE WHEN the request is to execute installations, create or modify a skill, or search for an existing capability before authoring one (gestion-skills).

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/mise-en-route`

<a id="skills-pipeline-ci-cd"></a>
### pipeline-ci-cd

- Identifiant : `skills/pipeline-ci-cd` · Type : Skill
- Tags : [ci-cd](#tag-ci-cd), [devops](#tag-devops)
- Version du composant : 1.1.0

**Description (EN)** : Detects the project stack from repository signals (lockfiles, manifests, scripts) and the CI/CD platform from its files (`.github/workflows`, `.gitlab-ci.yml`, `Jenkinsfile`), then generates a pragmatic GitHub Actions, GitLab CI or Jenkins pipeline with caching, matrix strategy and optional environment-gated deployment stages (staging, then production behind a manual approval). Use when the user wants to bootstrap a CI/CD pipeline, migrate between GitHub Actions and GitLab CI, audit whether pipeline steps match the real stack, or add safe deploy stages — FR: "génère le pipeline CI/CD", "migre ma CI vers GitHub Actions", "génère le Jenkinsfile", "ajoute un déploiement staging/prod". DO NOT USE WHEN the request is the six-control quality CI (deprecations, CVE, static analysis, quality gate — use integration-continue), running or inspecting an existing pipeline (use the gitlab skill), or writing the test suite itself (automatisation-tests).

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/pipeline-ci-cd`

<a id="skills-plan-de-test"></a>
### plan-de-test

- Identifiant : `skills/plan-de-test` · Type : Skill
- Tags : [quality-assurance](#tag-quality-assurance), [sdlc](#tag-sdlc), [test-management](#tag-test-management), [testing](#tag-testing)
- Version du composant : 1.0.0

**Description (EN)** : Produces a structured test plan for a project, test level or test type, laid out along ISO/IEC/IEEE 29119-3 §7.2 (context, stakeholders, communication, risk register, test strategy, activities, staffing, schedule) and ISTQB CTFL v4.0 test planning — structured along it, never claimed conformant; every tailoring is declared. Four numbered deliverables plus a living journal: scope and context, test approach (levels, types, entry and exit criteria, test data), organisation (responsibilities, severity scale), then schedule, environments, deliverables and risks. Zero invention: dates, names, contractual thresholds and headcount are never guessed — they become open clarifications and the plan stays DRAFT. Triggers FR: « rédige le plan de test », « stratégie de test », « critères d'entrée / de sortie ». DO NOT USE WHEN the work is designing the test cases themselves (conception-tests), framing the functional need (cadrage-fonctionnel), or wiring tests into a pipeline (integration-continue).

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/plan-de-test`

<a id="skills-recherche-approfondie"></a>
### recherche-approfondie

- Identifiant : `skills/recherche-approfondie` · Type : Skill
- Tags : [architecture](#tag-architecture), [documentation](#tag-documentation), [research](#tag-research)
- Version du composant : 1.0.0
- Compatibilité : Requires Python 3.8+ (standard library only) and web access for the sub-agents. Runs on Linux, macOS and Windows. Best isolation needs Claude Code with the relais-recherche and recherche-web agents of this marketplace (tool allowlists and frontmatter hooks enforced); Copilot CLI runs them with instruction-level guards only; otherwise a declared degraded mode. Not supported on OpenCode: installing these agents there crashes OpenCode at startup.

**Description (EN)** : Runs source-backed desk research in human-validated phases: a research plan (items to study, fields to collect, as plan.json / champs.json), then parallel per-item web investigation where every value carries a source URL and consultation date or is marked [incertain], script-checked completeness, and a Markdown report generated by a bundled script that lists every unestablished point. Suited to technology or vendor selection, tool comparisons, benchmarks and state-of-the-art surveys; resumes an interrupted research without rewriting existing results. Adapted from Weizhena/Deep-Research-skills (MIT). Triggers FR: "fais un comparatif sourcé", "recherche approfondie sur…", "état de l'art", "benchmark des solutions", "aide-moi à choisir entre X, Y et Z", "reprends la recherche". DO NOT USE WHEN investigating an observed failure, error or log (diagnostic-technique), checking whether an agent skill already exists before authoring one (gestion-skills), or a single factual question needing no plan.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/recherche-approfondie`

<a id="skills-recherche-skills-existantes"></a>
### recherche-skills-existantes

- Identifiant : `skills/recherche-skills-existantes` · Type : Skill
- Tags : [authoring](#tag-authoring), [governance](#tag-governance), [research](#tag-research)
- Version du composant : 1.0.0

**Description (EN)** : Runs a source-backed, scored audit of publicly available Agent Skills for a stated need (catalogues, GitHub repositories, SKILL.md files, scripts, licences, checked against official documentation) and produces a research report ending in REUSE, ADAPT, CREATE or INSUFFICIENT_RESEARCH, with a structured output for the next step. Never writes the new skill itself. Triggers FR: "recherche approfondie de skills existantes", "audite les skills publiques pour…", "compare les skills Kubernetes disponibles", "rapport de recherche avant de créer une skill". DO NOT USE WHEN a quick catalogue-level "does a skill already exist" decision inside the authoring workflow is enough (gestion-skills), the research is a generic technology or vendor comparison (recherche-approfondie), or the new skill must be written.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/recherche-skills-existantes`

<a id="skills-retro-documentation"></a>
### retro-documentation

- Identifiant : `skills/retro-documentation` · Type : Skill
- Tags : [architecture](#tag-architecture), [documentation](#tag-documentation), [reverse-engineering](#tag-reverse-engineering), [sdlc](#tag-sdlc)
- Version du composant : 1.0.0

**Description (EN)** : Reconstructs the documentation of an existing system from heterogeneous sources — source code, existing docs, mockups, screens, database schemas — into a sourced, traceable reference document. Method-driven (Chikofsky & Cross redocumentation, C4 model, arc42, ISO/IEC/IEEE 42010 views, Diátaxis, ER modeling), zero invention, shared quality gate each step. Run the full journey OR any single artifact: source inventory & qualification (SRC-*), functional/technical analysis per scope, iteration consolidation (single / best / merge), the consolidated retro-doc document, or the export (Markdown / Word / PDF). Triggers FR: "rétro-doc", "documente l'existant", "reverse ce code", "reconstruis la doc", "génère la doc à partir du code / des schémas" — even without the word "rétro-doc". DO NOT USE WHEN the work is a forward functional spec from a need or CDC (that is functional framing) — this skill documents what ALREADY exists.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/retro-documentation`

<a id="skills-revue-architecture-vsa"></a>
### revue-architecture-vsa

- Identifiant : `skills/revue-architecture-vsa` · Type : Skill
- Tags : [architecture](#tag-architecture), [code-review](#tag-code-review), [quality](#tag-quality)
- Version du composant : 1.0.0

**Description (EN)** : Reviews a codebase or a diff against Vertical Slice Architecture (VSA) principles, without modifying the code, on projects that have adopted VSA as their target architecture. Checks that code is organized by feature/use case rather than by technical layer, that slices stay independent, and that shared/core code represents genuine cross-cutting concepts rather than copy-avoidance. Classifies every violation by severity (blocker/major/minor) and returns an APPROVE / CHANGE_REQUESTED / REJECT decision. Triggers FR: "revue de l'architecture VSA", "est-ce que ce découpage respecte le slicing par feature", "vérifie qu'on n'a pas recréé une architecture en couches", "audite l'organisation des features avant de merger". DO NOT USE WHEN code must be written or fixed (generation-code), when the review is a general quality review against the shared grid - SOLID/Clean Code, test falsifiability, secrets - rather than feature/layer organization (revue-code), or when it targets accessibility only (rgaa).

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/revue-architecture-vsa`

<a id="skills-revue-code"></a>
### revue-code

- Identifiant : `skills/revue-code` · Type : Skill
- Tags : [code-review](#tag-code-review), [quality](#tag-quality), [sdlc](#tag-sdlc)
- Version du composant : 1.2.0

**Description (EN)** : Reviews a supplied change set (diff, branch, MR or explicit file list) against a shared quality grid — stack conformity, layer separation, SOLID/Clean Code, test falsifiability, per-criterion coverage, scope containment, hardcoded secrets — the same grid the generation-code skill applies as the author's self-check, here applied as an independent critical review with anchored findings and an APPROVE / CHANGE_REQUESTED / REJECT verdict. Method skill of the code-reviewer agent; also usable directly in the main thread. Triggers FR: "revue de code", "relis ce diff / cette branche / cette MR", "applique la grille de revue", "passe ce code en revue qualité" — even without the word "review". DO NOT USE WHEN code must be written or fixed (generation-code), when acceptance tests must be designed from criteria (conception-tests), when the review targets accessibility only (rgaa), when it targets the feature/slice split of a codebase that adopted VSA (revue-architecture-vsa), or when no change set exists yet.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/revue-code`

<a id="skills-rgaa"></a>
### rgaa

- Identifiant : `skills/rgaa` · Type : Skill
- Tags : [accessibility](#tag-accessibility), [aria](#tag-aria), [frontend](#tag-frontend), [rgaa](#tag-rgaa), [wcag](#tag-wcag)
- Version du composant : 1.2.0
- Compatibilité : Automated audits require Node.js >=20, the bundled npm lockfile dependencies and the Chromium revision installed by that Playwright version. Supports Linux, macOS and Windows; system browser libraries may be required on Linux. Static review remains possible without browser tooling, with explicit limits.

**Description (EN)** : Audits existing web pages or front-end components against RGAA 4.1.2 (WCAG 2.1 A and AA), combining a scoped Playwright/axe-core pass, static review and explicitly identified manual checks. Clarifies the target and supporting documents before scanning, then saves a French Markdown report and the automated evidence with concrete remediation guidance. Use when the user asks for an accessibility audit, a WCAG/RGAA review or an a11y report — FR: "audite l'accessibilité", "vérifie la conformité RGAA", "rapport d'accessibilité", "analyse les contrastes / le clavier / le focus". DO NOT USE WHEN the task is UI implementation or refactoring (generation-code), or a purely visual redesign without an accessibility objective.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/rgaa`

<a id="skills-tma-correction"></a>
### tma-correction

- Identifiant : `skills/tma-correction` · Type : Skill
- Tags : [bugfix](#tag-bugfix), [jira](#tag-jira), [maintenance](#tag-maintenance), [sdlc](#tag-sdlc), [tma](#tag-tma)
- Version du composant : 1.1.0

**Description (EN)** : Turns a bug report — a Jira ticket or a plain-text prompt describing an observed defect — into a reproduced, root-caused defect on an EXISTING application, fixed on a fix/* branch with a test failing first then passing (without a Jira key, asks whether to create one). Diagnoses against the actual codebase, produces a sourced root-cause report validated by a human before the fix; delegates the fix to generation-code and the regression test to conception-tests; opens the branch/MR, updates the ticket (gitlab, jira), proposes doc-update text, never edits the spec. Zero invention, zero drive-by refactor. Full journey or single artifact. Triggers FR: "corrige ce bug", "trouve la cause racine". DO NOT USE WHEN the request describes a new capability (tma-evolution), the ticket must only be analysed into requirements (expression-besoin), the work is a feature to split into user stories (orchestrator agent), there is no existing application, or only a diagnosis is wanted with no fix to deliver (diagnostic-technique).

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/tma-correction`

<a id="skills-tma-evolution"></a>
### tma-evolution

- Identifiant : `skills/tma-evolution` · Type : Skill
- Tags : [evolution](#tag-evolution), [jira](#tag-jira), [maintenance](#tag-maintenance), [sdlc](#tag-sdlc), [tma](#tag-tma)
- Version du composant : 1.0.0

**Description (EN)** : Turns an evolution request — a Jira ticket or a plain-text prompt — into an impact-assessed change on an EXISTING application, on a feat/* branch respecting current codebase conventions, zero unsolicited refactor (without a Jira key, asks whether to create one). A sourced impact analysis (risks, non-regression perimeter) is validated by a human before any code; implementation is delegated to generation-code, tests to conception-tests; opens the branch/MR and updates the ticket (gitlab, jira); proposes doc-update text, never edits the spec. Run the full journey or a single artifact. Triggers FR: "traite ce ticket Jira", "évolution sur l'existant", "fais l'étude d'impact". DO NOT USE WHEN the request is a defect/regression (tma-correction), the ticket must only be analysed into requirements (expression-besoin), the work is a feature decomposed into user stories through the feature pipeline (orchestrator agent), or there is no existing application (greenfield — cadrage-fonctionnel).

**Installation** : `apm install DocaposteInno/ilex-market/.apm/skills/tma-evolution`

## Agents

<a id="agents-code-reviewer"></a>
### code-reviewer

- Identifiant : `agents/code-reviewer` · Type : Agent
- Tags : [code-review](#tag-code-review), [quality](#tag-quality), [read-only](#tag-read-only), [security](#tag-security)
- Version du composant : 1.1.2
- Compatibilité : Not supported on OpenCode: its tools field rejects the string used by this agent (see docs/agents.md section 5.1).

**Description (EN)** : Inspects a supplied diff or set of changed files read-only and returns a structured Markdown review with anchored findings ranked by severity (Blocker / Major / Minor), calibrated security notes, and an explicit APPROVE / CHANGE_REQUESTED / REJECT verdict derived from a mechanical rule. Use this agent when changes are ready for review — after an implementation step reports completion, on a pull request / merge request, or before an MR is opened — including when delegated by an orchestrator agent. Triggers on requests to review or critique a diff, a branch, a PR or an MR ("relire le code", "revue de code", "relecture avant MR"). DO NOT USE WHEN code must be written, fixed or refactored (use the developer agent or the generation-code skill), when test cases must be designed (use qa-engineer), or when no change set exists yet.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/agents/code-reviewer.agent.md`

<a id="agents-developer"></a>
### developer

- Identifiant : `agents/developer` · Type : Agent
- Tags : [code-generation](#tag-code-generation), [development](#tag-development), [feature-pipeline](#tag-feature-pipeline), [implementation](#tag-implementation), [sdlc](#tag-sdlc)
- Version du composant : 1.0.4
- Accompagnements requis : [skills/generation-code](#skills-generation-code)

**Description (EN)** : Implements scoped features and fixes from an active user story — or, when available, a functional/technical analysis — writing code into the declared repository and handing back a structured summary. Operates non-interactively without asking questions or expanding scope. Use this agent when an implementation task is ready to execute and you want the large volume of intermediate tokens (file reads, edits, build output) isolated from the main thread; the orchestrator should delegate to it proactively as the impl step of the feature-pipeline. DO NOT USE WHEN the change set needs review (code-reviewer), when acceptance-test cases must be designed (qa-engineer), or when the work still needs framing or decomposition into user stories (orchestrator).

**Installation** : `apm install DocaposteInno/ilex-market/.apm/agents/developer.agent.md`

<a id="agents-orchestrator"></a>
### orchestrator

- Identifiant : `agents/orchestrator` · Type : Agent
- Tags : [feature-pipeline](#tag-feature-pipeline), [orchestration](#tag-orchestration), [sdlc](#tag-sdlc)
- Version du composant : 1.1.3
- Accompagnements requis : [agents/code-reviewer](#agents-code-reviewer), [agents/developer](#agents-developer), [agents/qa-engineer](#agents-qa-engineer), [skills/backlog-produit](#skills-backlog-produit), [skills/gitlab](#skills-gitlab), [skills/jira](#skills-jira)

**Description (EN)** : Drives the feature-pipeline end to end: decomposes a feature into user stories, then coordinates implementation, code review, and QA before pushing results to Jira. Delegates one level deep to the developer, code-reviewer, and qa-engineer subagents and invokes the jira, backlog-produit and gitlab skills directly; every hand-off between specialists routes back through this agent. Use this agent when a feature — a Jira ticket (e.g. PROJ-123) or a FEAT-xxx code — must be decomposed into user stories and delivered through review, up to a submitted MR. Use proactively to delegate as soon as a feature delivery request is detected. DO NOT USE WHEN a single specialist task is requested directly — implementation only (developer), review only (code-reviewer), test design only (qa-engineer) — when the ticket is a maintenance change on an existing application — evolution or defect: tma-evolution / tma-correction skills — or when no feature reference or delivery intent exists.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/agents/orchestrator.agent.md`

<a id="agents-qa-engineer"></a>
### qa-engineer

- Identifiant : `agents/qa-engineer` · Type : Agent
- Tags : [feature-pipeline](#tag-feature-pipeline), [quality-assurance](#tag-quality-assurance), [testing](#tag-testing)
- Version du composant : 1.0.2
- Accompagnements requis : [instructions/anti-auto-validation](#instructions-anti-auto-validation), [skills/conception-tests](#skills-conception-tests)

**Description (EN)** : Maps acceptance criteria to a test-coverage matrix and generates executable test cases (Gherkin scenarios, Robot Framework scripts) traceable to user stories and functional requirements. Use this agent when a feature needs test design or test generation, or to run testing concurrently with implementation on the same user story (parallel branch of feature-pipeline). Use proactively once acceptance criteria are stable, before or alongside development. DO NOT USE WHEN production code or co-located unit tests must be written (developer), when a change set must be reviewed (code-reviewer), or when the user stories and acceptance criteria themselves still need writing (backlog).

**Installation** : `apm install DocaposteInno/ilex-market/.apm/agents/qa-engineer.agent.md`

<a id="agents-recherche-web"></a>
### recherche-web

- Identifiant : `agents/recherche-web` · Type : Agent
- Tags : [documentation](#tag-documentation), [research](#tag-research)
- Version du composant : 1.0.1
- Compatibilité : Not supported on OpenCode: installing this agent crashes startup (tools field). Intended for delegation by relais-recherche; tool isolation depends on the host.

**Description (EN)** : Researches one item on the web and returns a single JSON object of sourced field values, each with its source URL and consultation date or marked [incertain]. Web-only tool scope (no file, shell or agent access): where the harness enforces it, a prompt injection in a visited page cannot write, execute or read local data. Use this agent only when delegated by the relais-recherche agent of the recherche-approfondie skill. DO NOT USE WHEN the user asks a question directly, when files must be read or written, or when a failure must be investigated (diagnostic-technique skill).

**Installation** : `apm install DocaposteInno/ilex-market/.apm/agents/recherche-web.agent.md`

<a id="agents-relais-recherche"></a>
### relais-recherche

- Identifiant : `agents/relais-recherche` · Type : Agent
- Tags : [documentation](#tag-documentation), [research](#tag-research)
- Version du composant : 1.0.1
- Compatibilité : Not supported on OpenCode: installing this agent crashes startup (tools field). Claude Code enforces hooks; Copilot CLI relies on instructions. Intended for recherche-approfondie.
- Accompagnements requis : [agents/recherche-web](#agents-recherche-web)

**Description (EN)** : Relays the research of one item for the recherche-approfondie skill: delegates the web search to the web-only recherche-web agent, then writes its JSON reply verbatim to the draft path it was given. Holds no web or shell access. Under Claude Code, frontmatter hooks restrict its writes to .json files of a .brouillons/ folder inside the project and its delegation to recherche-web; elsewhere only its instructions do. It sees web text, so its one-line status reply is an instruction-level guard. Use this agent only when delegated by the recherche-approfondie skill in its Approfondir mode. DO NOT USE WHEN the user asks for research directly (recherche-approfondie skill), when a result must be validated or recorded (the skill's scripts do it), or for any other file writing.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/agents/relais-recherche.agent.md`

## Instructions

<a id="instructions-anti-auto-validation"></a>
### anti-auto-validation

- Identifiant : `instructions/anti-auto-validation` · Type : Instruction
- Tags : [development](#tag-development), [quality-assurance](#tag-quality-assurance), [testing](#tag-testing)
- Version du composant : 1.0.2
- Fichiers concernés (`applyTo`) : `**/{*Test.java,*Tests.java,*IT.java,*.test.ts,*.test.tsx,*.test.js,*.test.jsx,*.spec.ts,*.spec.tsx,*.spec.js,*.spec.jsx,*.feature,*.robot}`

**Description (EN)** : Every test assertion and Then step must check an observable, meaningful result — bans empty steps and vacuous assertions.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/instructions/anti-auto-validation.instructions.md`

<a id="instructions-java-spring-standards"></a>
### java-spring-standards

- Identifiant : `instructions/java-spring-standards` · Type : Instruction
- Tags : [development](#tag-development), [java](#tag-java), [spring](#tag-spring)
- Version du composant : 1.0.2
- Fichiers concernés (`applyTo`) : `**/{*.java,pom.xml,build.gradle,build.gradle.kts,settings.gradle,settings.gradle.kts}`

**Description (EN)** : Java 21+ / Spring Boot 3.4+ or 4.x coding standards — layered architecture, thin controllers, DTO/mapper boundaries, exception handling ProblemDetail (RFC 9457), naming and Definition of Done.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/instructions/java-spring-standards.instructions.md`

<a id="instructions-react-typescript-standards"></a>
### react-typescript-standards

- Identifiant : `instructions/react-typescript-standards` · Type : Instruction
- Tags : [development](#tag-development), [frontend](#tag-frontend), [react](#tag-react), [typescript](#tag-typescript)
- Version du composant : 1.0.3
- Fichiers concernés (`applyTo`) : `**/*.tsx`

**Description (EN)** : React and TypeScript coding standards: structure, components, hooks, typing, state, data fetching, styling, testing, naming, performance, accessibility.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/instructions/react-typescript-standards.instructions.md`

## Prompts

<a id="prompts-run-functional-framing"></a>
### run-functional-framing

- Identifiant : `prompts/run-functional-framing` · Type : Prompt
- Tags : [business-analysis](#tag-business-analysis), [requirements](#tag-requirements), [sdlc](#tag-sdlc)
- Version du composant : 1.0.1
- Accompagnements requis : [skills/cadrage-fonctionnel](#skills-cadrage-fonctionnel)

**Description (EN)** : Entry-point slash-command that launches the end-to-end functional framing (cadrage) workflow, sequencing the analyst from objectives through to the Spécification Fonctionnelle Générale (SFG). Runs the single cadrage-fonctionnel skill, one deliverable at a time, each closed by the shared quality-gate self-review.

**Installation** : `apm install DocaposteInno/ilex-market/.apm/prompts/run-functional-framing.prompt.md`
