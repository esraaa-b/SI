package tn.esprit.autolocapii.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autolocapii.domain.Equipement;
import tn.esprit.autolocapii.domain.Maintenance;
import tn.esprit.autolocapii.domain.Vehicule;
import tn.esprit.autolocapii.repository.IEquipementRepository;
import tn.esprit.autolocapii.repository.IMaintenanceRepository;
import tn.esprit.autolocapii.repository.IVehiculeRepository;
import tn.esprit.autolocapii.web.dto.AffectationEquipementDTO;
import tn.esprit.autolocapii.web.dto.AffectationMaintenanceDTO;

@Service
@RequiredArgsConstructor
@Transactional
public class AffectationService {

    private final IVehiculeRepository vehiculeRepository;
    private final IMaintenanceRepository maintenanceRepository;
    private final IEquipementRepository equipementRepository;

    public AffectationMaintenanceDTO affecterMaintenanceAVehicule(AffectationMaintenanceDTO dto) {
        Vehicule vehicule = vehiculeRepository.findById(dto.getVehiculeId())
                .orElseThrow(() -> new EntityNotFoundException("Véhicule introuvable avec id : " + dto.getVehiculeId()));

        Maintenance maintenance = maintenanceRepository.findById(dto.getMaintenanceId())
                .orElseThrow(() -> new EntityNotFoundException("Maintenance introuvable avec id : " + dto.getMaintenanceId()));

        maintenance.setVehicule(vehicule);
        maintenance.setDateDebut(dto.getDateIntervention());
        maintenance.setDateFin(dto.getDateIntervention());
        maintenance.setDescription(dto.getMotif());
        maintenance.setCout(dto.getCout() == null ? null : java.math.BigDecimal.valueOf(dto.getCout()));
        maintenanceRepository.save(maintenance);

        return AffectationMaintenanceDTO.builder()
                .vehiculeId(vehicule.getIdVehicule())
                .maintenanceId(maintenance.getIdMaintenance())
                .motif(dto.getMotif())
                .dateIntervention(dto.getDateIntervention())
                .cout(dto.getCout())
                .immatriculationVehicule(vehicule.getImmatriculation())
                .statutAffectation("AFFECTEE")
                .build();
    }

    public AffectationEquipementDTO affecterVehiculeAEquipement(AffectationEquipementDTO dto) {
        Vehicule vehicule = vehiculeRepository.findById(dto.getVehiculeId())
                .orElseThrow(() -> new EntityNotFoundException("Véhicule introuvable avec id : " + dto.getVehiculeId()));

        Equipement equipement = equipementRepository.findById(dto.getEquipementId())
                .orElseThrow(() -> new EntityNotFoundException("Équipement introuvable avec id : " + dto.getEquipementId()));

        vehicule.getEquipements().add(equipement);
        if (dto.getNomEquipement() != null) {
            equipement.setLibelle(dto.getNomEquipement());
        }
        vehiculeRepository.save(vehicule);

        return AffectationEquipementDTO.builder()
                .vehiculeId(vehicule.getIdVehicule())
                .equipementId(equipement.getIdEquipement())
                .nomEquipement(dto.getNomEquipement())
                .quantite(dto.getQuantite())
                .immatriculationVehicule(vehicule.getImmatriculation())
                .statutAffectation("AFFECTE")
                .build();
    }
}