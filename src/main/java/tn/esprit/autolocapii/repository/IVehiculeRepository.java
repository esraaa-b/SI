package tn.esprit.autolocapii.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapii.domain.Vehicule;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
}
