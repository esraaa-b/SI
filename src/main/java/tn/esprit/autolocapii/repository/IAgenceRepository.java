package tn.esprit.autolocapii.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapii.domain.Agence;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

}