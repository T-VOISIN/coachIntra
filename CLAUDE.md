# CLAUDE.md

Ce fichier est lu automatiquement par Claude Code au début de chaque session.
Il donne le contexte du projet et les règles à suivre pour coder.

## Contexte du projet

- **Nom** : coach
- **Objectif** : _à compléter (à quoi sert l'application, pour qui)_
- **Stack technique** :
  - **Base de données** : MySQL
  - **Back-end** : Java + Spring Boot (build Maven)
  - **Front-end** : Angular (TypeScript)
## Architecture (microservices)

```
Angular ──► API Gateway ──► user-service ──► MySQL (user_db)
                │      └──► autre-service ─► MySQL (autre_db)
                ▼
        Discovery Server (Eureka)      Config Server ◄── config-repo/
```

```
source/
├── backend/
│   ├── pom.xml             # POM parent : versions communes (Spring Boot, Spring Cloud, MapStruct)
│   ├── api-gateway/        # Spring Cloud Gateway : point d'entrée unique (port 8080), routage, CORS, vérif JWT
│   ├── discovery-server/   # Eureka : annuaire des services (port 8761)
│   ├── config-server/      # Spring Cloud Config : configuration centralisée (port 8888)
│   ├── config-repo/        # fichiers de config par service (user-service.yml…)
│   └── services/
│       ├── user-service/          # comptes, connexion, invitations, profils coach (port 8081, user_db)
│       ├── client-service/        # fiches clients, attribution aux coachs (port 8082, client_db)
│       ├── session-service/       # séances, validation, absences, remplacements (port 8083, session_db)
│       ├── billing-service/       # factures coach et client, numérotation, PDF, avoirs (port 8084, billing_db)
│       └── notification-service/  # envoi des e-mails, sans base de données (port 8085)
├── frontend/               # application Angular (port 4200)
│   └── src/app/
│       ├── core/           # singletons : auth, intercepteurs HTTP, guards
│       ├── shared/         # composants, pipes, directives réutilisables
│       └── features/       # un dossier par fonctionnalité métier
└── infra/
    ├── docker-compose.yml  # MySQL (et plus tard les services)
    └── mysql/init.sql      # création d'une base par service
```

### Principes
- **Une base par service** : un service ne lit jamais la base d'un autre. Il passe par son API.
- **Communication synchrone** entre services en REST via OpenFeign, en appelant le nom Eureka du service (jamais une URL en dur).
- **Le front n'appelle que l'API Gateway**, jamais un service directement.
- **Chaque service est autonome** : son propre `pom.xml`, ses migrations Flyway, ses tests, son déploiement.
- **Package racine** : `fr.com.coach.<nom>` (ex. `fr.com.coach.user`). `groupId` Maven : `fr.com.coach`.
- **Versions** : définies uniquement dans `backend/pom.xml`. Chaque service hérite de ce parent et ne fixe pas de version pour Spring Boot, Spring Cloud ou MapStruct.
- Pas de module de code partagé entre services, sauf besoin réel (on préfère dupliquer un petit DTO plutôt que coupler les services).
- Ports : services métier à partir de 8081, un port par service.

### Structure d'un microservice
```
<nom>-service/src/main/java/fr/com/coach/<nom>/
├── controller/   # endpoints REST
├── service/      # logique métier
├── repository/   # accès aux données (Spring Data JPA)
├── entity/       # entités JPA
├── dto/          # objets échangés via l'API
├── mapper/       # conversion entity <-> dto (MapStruct)
├── client/       # clients Feign vers les autres services
├── exception/    # exceptions métier + @RestControllerAdvice
└── config/       # configuration Spring
```
Migrations : `src/main/resources/db/migration/V1__init.sql`, etc.

### Ajouter un nouveau microservice
1. Créer `backend/services/<nom>-service/` avec la structure ci-dessus. Son `pom.xml` a pour parent `fr.com.coach:coach-backend` (`relativePath` : `../../pom.xml`).
2. Déclarer le module dans `backend/pom.xml` (`<module>services/<nom>-service</module>`).
3. Créer sa base dans `infra/mysql/init.sql` (`<nom>_db`).
4. Ajouter sa config dans `config-repo/<nom>-service.yml`.
5. Ajouter sa route dans l'API Gateway.

## Commandes utiles

Infra (depuis `source/infra/`) :
- Démarrer MySQL : `docker compose up -d` (copier `.env.example` en `.env` avant)

Back-end, ordre de démarrage : `config-server` → `discovery-server` → services → `api-gateway`.
Dans chaque dossier de service :
- Lancer : `./mvnw spring-boot:run`
- Tester : `./mvnw test`
- Construire : `./mvnw clean package`

Front-end (depuis `source/frontend/`) :
- Installer les dépendances : `npm install`
- Lancer en dev : `npm start` (`ng serve`)
- Lancer les tests : `npm test`
- Linter : `npm run lint`

## Règles pour coder

### Général
- Répondre et commenter en **français** ; nommer le code (variables, fonctions, fichiers) en **anglais**.
- Faire des changements petits et ciblés : ne modifier que ce qui est demandé.
- Privilégier un code simple et lisible plutôt qu'astucieux.
- Ne pas ajouter de dépendance sans en expliquer la raison.

### Style
- Noms explicites (pas d'abréviations obscures).
- Fonctions courtes, une seule responsabilité.
- Commentaires seulement quand le *pourquoi* n'est pas évident.
- Respecter le style et les conventions déjà présents dans le code.

### Qualité
- Écrire ou mettre à jour les tests quand on ajoute ou modifie une fonctionnalité.
- Vérifier que les tests et le linter passent avant de considérer une tâche terminée.
- Gérer les erreurs explicitement ; ne jamais les ignorer silencieusement.

### Back-end (Java / Spring Boot)
- Architecture en couches : `controller` → `service` → `repository`, avec des packages `entity` et `dto`.
- Les controllers ne contiennent pas de logique métier : ils délèguent aux services.
- Ne jamais exposer une entité JPA dans l'API : passer par des DTO.
- Injection de dépendances par constructeur (pas de `@Autowired` sur les champs).
- Valider les entrées avec Bean Validation (`@Valid`, `@NotNull`…).
- Gérer les erreurs de façon centralisée avec un `@RestControllerAdvice`.
- Tests : JUnit 5 + Mockito pour les services, `@WebMvcTest` pour les controllers.

### Base de données (MySQL)
- Le schéma évolue uniquement par des scripts de migration (Flyway), jamais à la main.
- `spring.jpa.hibernate.ddl-auto` à `validate` (jamais `update` ou `create` hors tests).
- Tables et colonnes en `snake_case`.
- Toujours des requêtes paramétrées (pas de concaténation de chaînes SQL).

### Front-end (Angular)
- Composants standalone et typage strict TypeScript (pas de `any`).
- Les appels HTTP passent par des services, jamais directement dans les composants.
- Un dossier par fonctionnalité (`features/`), le code partagé dans `shared/` et `core/`.
- Se désabonner des observables (`async` pipe ou `takeUntilDestroyed`).
- Respecter le guide de style officiel Angular (nommage `*.component.ts`, `*.service.ts`…).

### Design du front
- **Modèle visuel** : https://punchin.fr/ sert de référence pour les textures et d'inspiration pour le front (couleurs, typographie, ambiance, mise en page).
- S'en inspirer sans copier : ne pas reprendre son logo, ses images, ses textes ni sa marque.
- Centraliser couleurs, polices et espacements dans des variables (CSS/SCSS) pour garder un style cohérent.

### Sécurité
- Ne jamais écrire de secret (mot de passe, clé API, token) en dur dans le code.
- Utiliser des variables d'environnement (`.env`, non versionné).

### Git
- Ne pas committer ni pousser sans demande explicite.
- Messages de commit courts et clairs, en français, au présent (ex. « Ajoute la page de connexion »).
