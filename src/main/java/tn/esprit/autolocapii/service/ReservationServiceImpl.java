package tn.esprit.autolocapii.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapii.domain.Reservation;
import tn.esprit.autolocapii.exception.ResourceNotFoundException;
import tn.esprit.autolocapii.repository.IReservationRepository;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {
    private final IReservationRepository reservationRepository;

    @Override
    public Reservation create(Reservation reservation) {
        if (reservation == null) throw new IllegalArgumentException("Reservation est obligatoire");
        if (reservation.getIdReservation() != null) throw new IllegalArgumentException("Un nouvel élément ne doit pas avoir d'identifiant");
        valider(reservation);
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation findById(Long id) {
        return reservationRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
    }

    @Override
    public List<Reservation> findAll() { return reservationRepository.findAll(); }

    @Override
    public Reservation update(Long id, Reservation reservation) {
        if (reservation == null) throw new IllegalArgumentException("Reservation est obligatoire");
        Reservation existant = findById(id);
        valider(reservation);
        if (reservation.getDateDebut() != null) {
            existant.setDateDebut(reservation.getDateDebut());
        }
        if (reservation.getDateFin() != null) {
            existant.setDateFin(reservation.getDateFin());
        }
        if (reservation.getStatut() != null) {
            existant.setStatut(reservation.getStatut());
        }
        return reservationRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        if (!reservationRepository.existsById(id)) throw new ResourceNotFoundException("Reservation", id);
        reservationRepository.deleteById(id);
    }

    private void valider(Reservation value) {
        if (value.getStatut() == null) {
            throw new IllegalArgumentException("statut est obligatoire");
        }
        if (value.getDateDebut() == null) {
            throw new IllegalArgumentException("dateDebut est obligatoire");
        }
        if (value.getDateFin() == null) {
            throw new IllegalArgumentException("dateFin est obligatoire");
        }
        if (value.getDateFin() != null && value.getDateDebut() != null
                && value.getDateFin().isBefore(value.getDateDebut())) {
            throw new IllegalArgumentException("dateFin ne peut pas précéder dateDebut");
        }
    }
}

