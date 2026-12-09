package tn.esprit.autolocapii.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapii.domain.Maintenance;
import tn.esprit.autolocapii.exception.ResourceNotFoundException;
import tn.esprit.autolocapii.repository.IMaintenanceRepository;

@Service
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements IMaintenanceService {
    private final IMaintenanceRepository maintenanceRepository;

    @Override
    public Maintenance create(Maintenance maintenance) {
        if (maintenance == null) throw new IllegalArgumentException("Maintenance est obligatoire");
        if (maintenance.getIdMaintenance() != null) throw new IllegalArgumentException("Un nouvel élément ne doit pas avoir d'identifiant");
        valider(maintenance);
        return maintenanceRepository.save(maintenance);
    }

    @Override
    public Maintenance findById(Long id) {
        return maintenanceRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Maintenance", id));
    }

    @Override
    public List<Maintenance> findAll() { return maintenanceRepository.findAll(); }

    @Override
    public Maintenance update(Long id, Maintenance maintenance) {
        if (maintenance == null) throw new IllegalArgumentException("Maintenance est obligatoire");
        Maintenance existant = findById(id);
        valider(maintenance);
        if (maintenance.getDateDebut() != null) {
            existant.setDateDebut(maintenance.getDateDebut());
        }
        if (maintenance.getDateFin() != null) {
            existant.setDateFin(maintenance.getDateFin());
        }
        if (maintenance.getDescription() != null) {
            existant.setDescription(maintenance.getDescription());
        }
        return maintenanceRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        if (!maintenanceRepository.existsById(id)) throw new ResourceNotFoundException("Maintenance", id);
        maintenanceRepository.deleteById(id);
    }

    private void valider(Maintenance value) {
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

