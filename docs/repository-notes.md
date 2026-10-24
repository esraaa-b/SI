# Note technique — Atelier 3 : couche Repository (Spring Data JPA)

## 1. Choix des interfaces

Les neuf repositories sont des interfaces vides du package `tn.esprit.autoloc.repository`, nommées avec le
préfixe `I`. Spring Data génère leur implémentation (un proxy) au démarrage : aucune classe d'implémentation n'est
écrite, et l'annotation `@Repository` n'est pas nécessaire. Au démarrage, les logs indiquent
`Found 9 JPA repository interfaces`.

**Pourquoi `JpaRepository` pour toutes les entités.** `JpaRepository` cumule `ListCrudRepository`,
`ListPagingAndSortingRepository` et `QueryByExampleExecutor`, et ajoute les méthodes propres à JPA (`flush`,
`saveAndFlush`, `getReferenceById`…). Elle offre le CRUD, des `List` plutôt que des `Iterable` (plus pratiques :
`size()`, `get(i)`, `stream()`), le tri et la pagination. Les interfaces plus restreintes (`Repository`,
`CrudRepository`) n'apportent rien ici : on n'a aucune raison de restreindre volontairement l'accès, et la
pagination sera utile sur les listes qui grossissent (véhicules, clients, réservations).

| Interface | Étend | Justification |
|---|---|---|
| IAgenceRepository | JpaRepository<Agence, Long> | CRUD complet pour une entité autonome ; `findAll` renvoie une `List`. |
| IEmployeRepository | JpaRepository<Employe, Long> | CRUD complet ; un employé a son propre cycle de vie, indépendant de son agence. |
| IVehiculeRepository | JpaRepository<Vehicule, Long> | CRUD complet ; tri et pagination utiles pour un parc de véhicules qui peut être important. |
| IEquipementRepository | JpaRepository<Equipement, Long> | CRUD complet sur un référentiel simple, partagé entre plusieurs véhicules. |
| IClientRepository | JpaRepository<Client, Long> | CRUD complet ; pagination utile pour une liste de clients qui grandit. |
| IReservationRepository | JpaRepository<Reservation, Long> | CRUD complet ; tri possible par date (`Sort.by("dateDebut")`), pagination pour l'historique. |
| IContratRepository | JpaRepository<Contrat, Long> | CRUD complet, `findAll` renvoie une `List`, `saveAndFlush` disponible. `deleteById` passe par le contexte de persistance : la cascade `REMOVE` et l'`orphanRemoval` s'appliquent aux paiements. |
| IPaiementRepository | JpaRepository<Paiement, Long> | Créé pour lire les paiements. Dans une composition, l'enfant n'est modifié qu'à travers son parent : le code métier passe par le `Contrat` pour créer ou retirer un paiement. |
| IMaintenanceRepository | JpaRepository<Maintenance, Long> | CRUD complet ; une maintenance est consultée et enregistrée pour un véhicule donné. |

## 2. Points de compréhension retenus

- **`save`** : identifiant `null` → `persist` (INSERT, identifiant attribué par MySQL avec `IDENTITY`) ;
  identifiant renseigné → `merge` (SELECT puis UPDATE si des champs ont changé). On utilise l'objet retourné.
- **`findById`** renvoie un `Optional` : l'absence se traite explicitement.
- **`deleteById`** ne lève aucune exception si l'identifiant n'existe pas (Spring Data 3).
- **Iterable / List** : `CrudRepository.findAll` renvoie un `Iterable`, `ListCrudRepository` (donc
  `JpaRepository`) une `List`.
- **Suppressions en lot** : `deleteAllInBatch` et `deleteAllByIdInBatch` contournent le contexte de persistance.
  La cascade et l'`orphanRemoval` ne s'appliquent pas : supprimer ainsi des contrats laisserait des paiements
  orphelins ou ferait échouer la requête sur la contrainte de clé étrangère. On utilise `deleteById` / `delete`.
- **Depuis Spring Data 3**, `PagingAndSortingRepository` n'étend plus `CrudRepository` : `JpaRepository` réunit
  déjà les deux.

## 3. Anomalies SonarQube for IDE

> Cette partie se remplit en lançant l'analyse dans IntelliJ : clic droit sur le projet →
> *Analyze with SonarQube for IDE*, puis lecture du panneau SonarQube for IDE. Notez au moins trois anomalies
> réellement relevées sur votre code (import inutilisé, nom non conforme, méthode ou classe inutile,
> `@Data` sur une entité…), avec la règle et la correction.

| Anomalie SonarQube for IDE | Règle / explication | Correction apportée |
|---|---|---|
| à compléter | à compléter | à compléter |
| à compléter | à compléter | à compléter |
| à compléter | à compléter | à compléter |
