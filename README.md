# AutoLoc API

Projet Spring Boot (Java 17, Maven, MySQL) — Ateliers 1 à 5.

- `domain` : entités JPA, associations, énumérations
- `repository` : interfaces Spring Data JPA
- `service` : interfaces `I…Service` et implémentations `…ServiceImpl`
- `exception` : `ResourceNotFoundException`
- `web.controller` : contrôleurs REST, `GlobalExceptionHandler`, `OpenApiConfig`
- `docs/` : notes techniques de chaque atelier
- `postman/` : collection et environnement Postman

Mot de passe MySQL : variable d'environnement `DB_PASSWORD` (vide par défaut). Utiliser un JDK 17 ou 21.

API : `http://localhost:8080/api` — Swagger UI : `http://localhost:8080/api/swagger-ui.html`
