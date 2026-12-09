package tn.esprit.autolocapii.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapii.domain.Employe;


public interface IEmployeRepository extends JpaRepository<Employe, Long> {
}
