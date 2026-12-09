package tn.esprit.autolocapii.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autolocapii.web.dto.AffectationEquipementDTO;
import tn.esprit.autolocapii.web.dto.AffectationMaintenanceDTO;
import tn.esprit.autolocapii.service.AffectationService;

@RestController
@RequestMapping("/affectations")
@RequiredArgsConstructor
@Tag(name = "Affectations", description = "Affectation Maintenance-Véhicule et Véhicule-Équipement avec DTO & Validation")
public class AffectationController {

    private final AffectationService affectationService;

    @PostMapping("/maintenance-vehicule")
    @Operation(summary = "Affecter une maintenance à un véhicule")
    public ResponseEntity<AffectationMaintenanceDTO> affecterMaintenanceAVehicule(
            @Valid @RequestBody AffectationMaintenanceDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(affectationService.affecterMaintenanceAVehicule(dto));
    }

    @PostMapping("/vehicule-equipement")
    @Operation(summary = "Affecter un véhicule à un équipement")
    public ResponseEntity<AffectationEquipementDTO> affecterVehiculeAEquipement(
            @Valid @RequestBody AffectationEquipementDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(affectationService.affecterVehiculeAEquipement(dto));
    }
}