package cm.savoirplus.interaction.dto;

import cm.savoirplus.interaction.entity.Commentaire;
import java.time.LocalDateTime;

/** Ce que le back renvoie. */
public record CommentaireResponse(Long id, String contenu, LocalDateTime dateCreation, String auteur, Long parentId) {

    public static CommentaireResponse depuis(Commentaire c) {
        return new CommentaireResponse(
                c.getId(),
                c.getContenu(),
                c.getDateCreation(),
                c.getAuteur().getPrenom() + " " + c.getAuteur().getNom(),
                c.getParent() == null ? null : c.getParent().getId());
    }
}
