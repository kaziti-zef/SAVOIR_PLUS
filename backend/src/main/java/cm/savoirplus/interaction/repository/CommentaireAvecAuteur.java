package cm.savoirplus.interaction.repository;

import java.time.LocalDateTime;

/** Un commentaire et le nom de son auteur, lus en une seule requete. */
public interface CommentaireAvecAuteur {

    Long getId();

    String getContenu();

    LocalDateTime getDateCreation();

    Long getAuteurId();

    String getAuteur();

    Long getParentId();
}
