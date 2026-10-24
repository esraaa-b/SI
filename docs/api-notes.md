# Note technique — Atelier 5 : API REST, Postman et Swagger

Préfixe commun de l'API : `server.servlet.context-path=/api` (défini une seule fois dans `application.properties`).
Swagger UI : `http://localhost:8080/api/swagger-ui.html` — description OpenAPI : `http://localhost:8080/api/v3/api-docs`.
Collection Postman : `postman/AutoLoc.postman_collection.json`, environnement : `postman/local.postman_environment.json`.

## A. Endpoints

Les contrôleurs sont minces : ils ne contiennent aucune logique, ne dépendent que de l'interface du service
(champ `final`, `@RequiredArgsConstructor`) et ne connaissent pas les repositories. Les 404 et 400 viennent de
`ResourceNotFoundException` et `IllegalArgumentException`, traduites par le `GlobalExceptionHandler` (corps JSON :
`statut`, `message`, `horodatage`) ; le contrôleur ne les produit pas lui-même.

| Contrôleur | Verbe et route | Service appelé | Succès | Erreurs |
|---|---|---|---|---|
| AgenceController | GET /api/agences | IAgenceService.findAll() | 200 | — |
| AgenceController | GET /api/agences/{id} | IAgenceService.findById(id) | 200 | 404 |
| AgenceController | POST /api/agences | IAgenceService.create(entite) | 201 | 400 |
| AgenceController | PUT /api/agences/{id} | IAgenceService.update(id, entite) | 200 | 404, 400 |
| AgenceController | DELETE /api/agences/{id} | IAgenceService.deleteById(id) | 204 | 404 |
| EmployeController | GET /api/employes | IEmployeService.findAll() | 200 | — |
| EmployeController | GET /api/employes/{id} | IEmployeService.findById(id) | 200 | 404 |
| EmployeController | POST /api/employes | IEmployeService.create(entite) | 201 | 400 |
| EmployeController | PUT /api/employes/{id} | IEmployeService.update(id, entite) | 200 | 404, 400 |
| EmployeController | DELETE /api/employes/{id} | IEmployeService.deleteById(id) | 204 | 404 |
| VehiculeController | GET /api/vehicules | IVehiculeService.findAll() | 200 | — |
| VehiculeController | GET /api/vehicules/{id} | IVehiculeService.findById(id) | 200 | 404 |
| VehiculeController | POST /api/vehicules | IVehiculeService.create(entite) | 201 | 400 |
| VehiculeController | PUT /api/vehicules/{id} | IVehiculeService.update(id, entite) | 200 | 404, 400 |
| VehiculeController | DELETE /api/vehicules/{id} | IVehiculeService.deleteById(id) | 204 | 404 |
| EquipementController | GET /api/equipements | IEquipementService.findAll() | 200 | — |
| EquipementController | GET /api/equipements/{id} | IEquipementService.findById(id) | 200 | 404 |
| EquipementController | POST /api/equipements | IEquipementService.create(entite) | 201 | 400 |
| EquipementController | PUT /api/equipements/{id} | IEquipementService.update(id, entite) | 200 | 404, 400 |
| EquipementController | DELETE /api/equipements/{id} | IEquipementService.deleteById(id) | 204 | 404 |
| ClientController | GET /api/clients | IClientService.findAll() | 200 | — |
| ClientController | GET /api/clients/{id} | IClientService.findById(id) | 200 | 404 |
| ClientController | POST /api/clients | IClientService.create(entite) | 201 | 400 |
| ClientController | PUT /api/clients/{id} | IClientService.update(id, entite) | 200 | 404, 400 |
| ClientController | DELETE /api/clients/{id} | IClientService.deleteById(id) | 204 | 404 |
| ReservationController | GET /api/reservations | IReservationService.findAll() | 200 | — |
| ReservationController | GET /api/reservations/{id} | IReservationService.findById(id) | 200 | 404 |
| ReservationController | POST /api/reservations | IReservationService.create(entite) | 201 | 400 |
| ReservationController | PUT /api/reservations/{id} | IReservationService.update(id, entite) | 200 | 404, 400 |
| ReservationController | DELETE /api/reservations/{id} | IReservationService.deleteById(id) | 204 | 404 |
| ContratController | GET /api/contrats | IContratService.findAll() | 200 | — |
| ContratController | GET /api/contrats/{id} | IContratService.findById(id) | 200 | 404 |
| ContratController | POST /api/contrats | IContratService.create(entite) | 201 | 400 |
| ContratController | PUT /api/contrats/{id} | IContratService.update(id, entite) | 200 | 404, 400 |
| ContratController | DELETE /api/contrats/{id} | IContratService.deleteById(id) | 204 | 404 |
| MaintenanceController | GET /api/maintenances | IMaintenanceService.findAll() | 200 | — |
| MaintenanceController | GET /api/maintenances/{id} | IMaintenanceService.findById(id) | 200 | 404 |
| MaintenanceController | POST /api/maintenances | IMaintenanceService.create(entite) | 201 | 400 |
| MaintenanceController | PUT /api/maintenances/{id} | IMaintenanceService.update(id, entite) | 200 | 404, 400 |
| MaintenanceController | DELETE /api/maintenances/{id} | IMaintenanceService.deleteById(id) | 204 | 404 |
| PaiementController | GET /api/paiements | IPaiementService.findAll() | 200 | — |
| PaiementController | GET /api/paiements/{id} | IPaiementService.findById(id) | 200 | 404 |
| PaiementController | POST, PUT, DELETE /api/paiements… | aucun (non mappé) | — | 405 |

## B. Annotations Jackson

Les contrôleurs exposent directement les entités JPA : sans annotation, une association bidirectionnelle fait boucler
Jackson à l'infini (`StackOverflowError`).

| Association | Annotation retenue | Justification |
|---|---|---|
| Contrat.paiements ↔ Paiement.contrat | `@JsonManagedReference("contrat-paiements")` sur la liste, `@JsonBackReference("contrat-paiements")` sur `Paiement.contrat` | Seule vraie composition : les paiements se créent dans le JSON de leur contrat (cascade ALL). La liste est sérialisée, la référence arrière est omise, et à la lecture Jackson renseigne `paiement.contrat` automatiquement. |
| Agence.vehicules, Agence.employes | `@JsonIgnore` sur les listes | Le véhicule ou l'employé est créé seul et désigne son agence par un identifiant (`{ "agence": {"idAgence": 1} }`). L'attribut propriétaire (`agence`) reste sans annotation. |
| Client.reservations | `@JsonIgnore` | Même logique : la réservation désigne son client par identifiant. `@JsonBackReference` sur `Reservation.client` serait faux (propriété ignorée à la lecture, POST sans client). |
| Vehicule.maintenances | `@JsonIgnore` | La maintenance désigne son véhicule par identifiant. |
| Equipement.vehicules | `@JsonIgnore` | Côté inverse du `@ManyToMany` ; `Vehicule.equipements` (côté propriétaire) reste sérialisé. |
| Reservation.contrat | `@JsonIgnore` | Le contrat désigne sa réservation par identifiant (`Contrat.reservation`). |
| Proxys LAZY | `@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})` sur `Agence`, `Vehicule`, `Client`, `Reservation`, `Contrat`, `Equipement` | Un `@ManyToOne` LAZY est un proxy Hibernate que Jackson ne sait pas sérialiser (`No serializer found … ByteBuddyInterceptor`). Palliatif provisoire, qui disparaîtra avec les DTO. |

**`@JsonBackReference` ou `@JsonIgnore` ?** `@JsonBackReference` fonctionne par paire avec `@JsonManagedReference` :
il omet la propriété à l'écriture, mais permet de la reconstruire à la lecture (l'enfant retrouve son parent). C'est
adapté à une composition créée en une seule requête. `@JsonIgnore` ignore la propriété dans les deux sens : adapté à
un côté inverse qu'on n'envoie jamais dans le JSON, l'enfant désignant son parent par identifiant.

## C. Postman et Swagger

> À compléter avec ce que vous avez observé vous-même pendant l'atelier : les exemples ci-dessous sont ceux prévus
> par la collection fournie ; remplacez-les ou complétez-les par un cas réellement rencontré.

- **Postman** sert à tester : requêtes rejouables, scripts de vérification (`pm.test`) et enchaînement dans le
  Runner. Exemple : le scénario « Créer un contrat avec ses paiements (cascade) » vérifie qu'un seul POST crée le
  contrat et ses deux paiements, puis « Le paiement du contrat supprimé a disparu (404) » vérifie la cascade
  `REMOVE`.
- **Swagger UI** sert à documenter et explorer : la description est générée à partir des contrôleurs, donc toujours
  synchronisée avec le code, et chaque endpoint peut être essayé depuis le navigateur. Exemple : la section
  *Schemas* décrit `Contrat` (dont la liste `paiements`) sans rien écrire à la main, et `@ApiResponse` documente les
  codes 200, 404 et 400 de chaque opération.
- Ils sont complémentaires : Postman vérifie le comportement, Swagger décrit le contrat.

## D. Anomalies SonarQube for IDE

> Se remplit en lançant l'analyse (clic droit sur `web.controller` → *Analyze with SonarQube for IDE*). Notez au
> moins deux anomalies réellement relevées sur votre code, avec la règle, l'explication et la correction.

| Anomalie | Règle / explication | Correction apportée |
|---|---|---|
| à compléter | à compléter | à compléter |
| à compléter | à compléter | à compléter |

## E. Questions de compréhension

1. **Quel composant reçoit toutes les requêtes, et comment retrouve-t-il la méthode du contrôleur ?** Le
   `DispatcherServlet`, point d'entrée unique. Il interroge le `HandlerMapping`, qui retrouve le contrôleur et la
   méthode à partir du verbe HTTP et de l'URL (annotations `@RequestMapping`, `@GetMapping`…).
2. **Pourquoi `ContratController` dépend-il de `IContratService` et non de `ContratRepository` ni de
   `ContratServiceImpl` ?** Le contrôleur ne doit contenir aucune logique métier ni accéder aux données : il passe
   par le service, qui porte les règles. Dépendre de l'interface, et non de l'implémentation, garde les couches
   faiblement couplées et permet de remplacer l'implémentation sans toucher au contrôleur.
3. **Pourquoi 201 pour un POST, 204 pour un DELETE, 404 et non 500 pour une ressource absente ?** 201 signale
   qu'une ressource a été créée ; 204 signale un succès sans corps à renvoyer. Une ressource absente est une erreur
   du client (identifiant inconnu), pas une défaillance du serveur : `ResourceNotFoundException` est traduite en
   404 par le `GlobalExceptionHandler`, alors qu'une exception non gérée donnerait un 500.
4. **Pourquoi `PaiementController` n'expose-t-il que des GET ? Quelle réponse pour un POST `/api/paiements` ?** Un
   paiement n'existe que rattaché à son contrat (composition) : il est créé, modifié et supprimé à travers le
   `Contrat` (cascade et `orphanRemoval`). Aucun `@PostMapping` n'existe, donc Spring répond
   **405 Method Not Allowed**.
5. **Risques de l'exposition directe des entités JPA ? Pourquoi `@JsonManagedReference` pour `Contrat.paiements` et
   `@JsonIgnore` pour `Agence.vehicules` ?** Exposer les entités couple l'API au schéma de la base (toute
   modification du modèle change le contrat de l'API), dévoile des champs internes, provoque des boucles de
   sérialisation et des problèmes de proxys LAZY ; les DTO (Chapitre 10) règlent cela. Les paiements sont créés
   dans le JSON de leur contrat (composition) : la paire Managed/Back permet de les écrire et de les relire.
   Un véhicule est créé seul et désigne son agence par identifiant : la liste inverse n'a pas besoin d'être dans le
   JSON, donc `@JsonIgnore` suffit.

## Remarque sur la version de SpringDoc

Le projet est en Spring Boot 3.2.4. La série SpringDoc 2.8.x citée dans l'énoncé cible des versions plus récentes
de Spring Framework : j'ai retenu la série **2.5.x** (`springdoc-openapi-starter-webmvc-ui` 2.5.0), compatible avec
Spring Boot 3.2.x.
