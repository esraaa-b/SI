package tn.esprit.autolocapii.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapii.domain.Reservation;
public interface IReservationRepository extends JpaRepository<Reservation, Long> {
}
