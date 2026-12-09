package tn.esprit.autolocapii.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AffectationEquipementDTO {

    @NotNull(message = "L'identifiant du véhicule est obligatoire")
    @Positive(message = "L'identifiant du véhicule doit être strictement positif")
    private Long vehiculeId;

    @NotNull(message = "L'identifiant de l'équipement est obligatoire")
    @Positive(message = "L'identifiant de l'équipement doit être strictement positif")
    private Long equipementId;

    @NotBlank(message = "Le nom de l'équipement est obligatoire")
    @Size(min = 2, max = 80, message = "Le nom de l'équipement doit contenir entre 2 et 80 caractères")
    private String nomEquipement;

    @NotNull(message = "La quantité est obligatoire")
    @Positive(message = "La quantité doit être supérieure à 0")
    private Integer quantite;

    // Champs retournés dans la réponse DTO
    private String immatriculationVehicule;
    private String statutAffectation;
}