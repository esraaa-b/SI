package tn.esprit.autolocapii.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AffectationMaintenanceDTO {

    @NotNull(message = "L'identifiant du véhicule est obligatoire")
    @Positive(message = "L'identifiant du véhicule doit être strictement positif")
    private Long vehiculeId;

    @NotNull(message = "L'identifiant de la maintenance est obligatoire")
    @Positive(message = "L'identifiant de la maintenance doit être strictement positif")
    private Long maintenanceId;

    @NotBlank(message = "Le motif de la maintenance est obligatoire")
    @Size(min = 3, max = 120, message = "Le motif doit contenir entre 3 et 120 caractères")
    private String motif;

    @NotNull(message = "La date d'intervention est obligatoire")
    private LocalDate dateIntervention;

    @NotNull(message = "Le coût est obligatoire")
    @PositiveOrZero(message = "Le coût doit être supérieur ou égal à 0")
    private Double cout;

    // Champs retournés dans la réponse DTO
    private String immatriculationVehicule;
    private String statutAffectation;
}