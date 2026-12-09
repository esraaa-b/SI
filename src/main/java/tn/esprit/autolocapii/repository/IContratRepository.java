package tn.esprit.autolocapii.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapii.domain.Contrat;
public interface IContratRepository extends JpaRepository<Contrat, Long> {
}
