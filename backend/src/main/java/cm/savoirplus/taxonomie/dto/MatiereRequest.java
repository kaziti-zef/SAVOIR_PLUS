package cm.savoirplus.taxonomie.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** Ce que le front envoie pour creer une matiere. */
public record MatiereRequest(
        @NotBlank(message = "Le nom est obligatoire.")
        @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères.")
        String nom,

        @NotBlank(message = "Le code est obligatoire.")
        @Size(max = 20, message = "Le code ne doit pas dépasser 20 caractères.")
        String code,

        @NotNull(message = "Le système éducatif est obligatoire.")
        Long systemeId) {
}
