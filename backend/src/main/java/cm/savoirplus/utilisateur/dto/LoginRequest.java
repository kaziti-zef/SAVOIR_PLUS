package cm.savoirplus.utilisateur.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Ce que le front envoie pour se connecter. */
public record LoginRequest(
        @NotBlank(message = "L'e-mail est obligatoire.")
        @Size(max = 255, message = "L'e-mail ne doit pas dépasser 255 caractères.")
        String email,

        @NotBlank(message = "Le mot de passe est obligatoire.")
        String password) {
}
