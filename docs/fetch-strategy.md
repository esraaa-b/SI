# Stratégie de fetch et de cascade — AutoLoc (Atelier 2)

Principes retenus :

- **Fetch** : toutes les associations sont en `LAZY`, y compris les `@ManyToOne` et `@OneToOne`
  (EAGER par défaut en JPA) afin d'éviter de charger toute la chaîne d'objets liés à chaque lecture.
- **Cascade** : uniquement lorsque l'enfant ne peut pas vivre sans son parent (composition) ou
  lorsque l'enregistrement du parent doit entraîner celui de ses nouveaux enfants (`PERSIST`).
  Jamais de `REMOVE` sur une entité qui doit survivre à son parent.
- **Côté propriétaire** : toujours le côté `@ManyToOne` (ou `@OneToOne` / `@JoinTable`) qui porte la clé
  étrangère ; le côté inverse utilise `mappedBy` et ne crée aucune colonne.

| Association | Fetch | Cascade | Justification |
|---|---|---|---|
| Contrat → Paiement | LAZY | ALL + orphanRemoval | Un paiement n'existe que rattaché à son contrat (composition) : supprimer le contrat supprime ses paiements, et retirer un paiement de la liste le supprime en base. La liste n'est chargée que si on appelle `getPaiements()`. |
| Agence → Vehicule | LAZY | Aucune | Un véhicule survit à la suppression de son agence (il peut être réaffecté). La liste de véhicules d'une agence peut être volumineuse : on ne la charge qu'à la demande. Propriétaire : `Vehicule.id_agence`. |
| Agence → Employe | LAZY | Aucune | Un employé est une entité autonome, qui peut changer d'agence ; supprimer une agence ne doit pas supprimer des personnes. Propriétaire : `Employe.id_agence`. |
| Vehicule ↔ Equipement | LAZY | Aucune | Les équipements (GPS, siège bébé…) sont partagés entre plusieurs véhicules : supprimer un véhicule ne doit pas supprimer un équipement utilisé ailleurs. `Set` pour éviter les doublons et les delete/insert en masse que Hibernate fait sur une `List` en `@ManyToMany`. Table de jointure `vehicule_equipement`, propriétaire côté `Vehicule`. |
| Client → Reservation | LAZY | PERSIST | Enregistrer un client avec de nouvelles réservations les enregistre aussi. Pas de `REMOVE` : l'historique des réservations doit être conservé (traçabilité, facturation) même si le client est supprimé. Propriétaire : `Reservation.id_client`. |
| Reservation → Vehicule | LAZY | Aucune | Plusieurs réservations (successives) référencent le même véhicule, qui a son propre cycle de vie. Charger une réservation ne doit pas charger le véhicule systématiquement. Propriétaire : `Reservation.id_vehicule`. |
| Reservation ↔ Contrat | LAZY | ALL (côté Reservation) | Le contrat n'existe que pour sa réservation : il est créé, mis à jour et supprimé avec elle. Propriétaire : `Contrat.id_reservation`. Remarque : côté inverse (`Reservation.contrat`), Hibernate ne peut pas réellement différer un `@OneToOne` sans amélioration de bytecode (il doit interroger la base pour savoir si le contrat existe) ; le `LAZY` est donc effectif côté `Contrat.reservation`, pas côté `Reservation.contrat`. |
| Vehicule → Maintenance | LAZY | PERSIST | Enregistrer un véhicule avec de nouvelles maintenances les enregistre aussi. Pas de `REMOVE` : l'historique de maintenance est une donnée d'exploitation à conserver. Propriétaire : `Maintenance.id_vehicule`. |

## Points d'attention

- Pas de `@Data` sur les entités : `toString`/`hashCode` parcourraient les deux côtés d'une association
  bidirectionnelle (`StackOverflowError`). Lombok est limité à `@Getter`, `@Setter`, `@NoArgsConstructor`,
  `@AllArgsConstructor`.
- Les associations bidirectionnelles sont synchronisées par des méthodes utilitaires
  (`Contrat.addPaiement`, `Client.addReservation`, `Vehicule.addMaintenance`, `Vehicule.addEquipement`,
  `Reservation.setContrat`), car le côté propriétaire est celui qui est persisté.
- Accès à une collection `LAZY` hors transaction : `LazyInitializationException`. À traiter par des
  requêtes dédiées (Atelier 7) plutôt qu'en repassant en `EAGER`.
- Colonne de clé étrangère de `Paiement` : nom généré par Hibernate (`contrat_id_contrat`), comme demandé
  dans l'énoncé ; les autres clés étrangères sont nommées explicitement avec `@JoinColumn` selon le tableau
  de l'énoncé (`id_agence`, `id_client`, `id_vehicule`, `id_reservation`).
