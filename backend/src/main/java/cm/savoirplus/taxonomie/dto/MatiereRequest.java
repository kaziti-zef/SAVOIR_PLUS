package cm.savoirplus.taxonomie.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** Ce que le front envoie pour creer une matiere. */
public record MatiereRequest(
        @NotBlank(message = "Name is required.")
        @Size(max = 100, message = "Name must not exceed 100 characters.")
        String name,

        @NotBlank(message = "Code is required.")
        @Size(max = 20, message = "Code must not exceed 20 characters.")
        String code,

        @NotNull(message = "Education system is required.")
        Long systemId) {
}
