package cm.savoirplus.interaction.dto;

import cm.savoirplus.interaction.repository.CommentaireAvecAuteur;
import java.time.LocalDateTime;

/** Ce que le back renvoie. estAuteur : vrai si le commentaire appartient a l'utilisateur connecte. */
public record CommentaireResponse(Long id, String contenu, LocalDateTime dateCreation, String auteur, Long parentId,
                                  boolean estAuteur) {

    public static CommentaireResponse depuis(CommentaireAvecAuteur c, Long utilisateurId) {
        return new CommentaireResponse(c.getId(), c.getContenu(), c.getDateCreation(), c.getAuteur(),
                c.getParentId(), c.getAuteurId().equals(utilisateurId));
    }
}
