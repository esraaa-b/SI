package tn.esprit.autolocapii.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapii.domain.Paiement;
public interface IPaiementRepository extends JpaRepository<Paiement, Long> {
}
