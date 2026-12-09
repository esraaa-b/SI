package tn.esprit.autolocapii.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapii.domain.Equipement;
public interface IEquipementRepository extends JpaRepository<Equipement, Long> {
}
