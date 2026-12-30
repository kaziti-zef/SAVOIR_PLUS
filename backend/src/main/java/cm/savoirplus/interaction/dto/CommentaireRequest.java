package cm.savoirplus.interaction.dto;

import jakarta.validation.constraints.NotBlank;

/** Ce que le front envoie pour commenter. parentId : le commentaire auquel on repond, facultatif. */
public record CommentaireRequest(
        @NotBlank(message = "Le commentaire est obligatoire.")
        String contenu,

        Long parentId) {
}
