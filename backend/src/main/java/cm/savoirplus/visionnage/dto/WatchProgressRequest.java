package cm.savoirplus.visionnage.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

/** Ce que le lecteur video envoie pendant la lecture. */
public record WatchProgressRequest(
        @NotNull(message = "La position est obligatoire.")
        @PositiveOrZero(message = "La position ne peut pas être négative.")
        Integer positionSeconds,

        @NotNull(message = "Indiquez si la vidéo est terminée.")
        Boolean completed) {
}
