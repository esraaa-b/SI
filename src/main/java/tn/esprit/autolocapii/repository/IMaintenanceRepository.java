package tn.esprit.autolocapii.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapii.domain.Maintenance;
public interface IMaintenanceRepository extends JpaRepository<Maintenance, Long> {
}
