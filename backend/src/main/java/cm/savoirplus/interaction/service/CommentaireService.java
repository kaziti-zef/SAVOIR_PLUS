package cm.savoirplus.interaction.service;

import cm.savoirplus.interaction.dto.CommentaireResponse;
import java.util.List;

public interface CommentaireService {

    /** Les commentaires visibles d'une lecon et leurs reponses, du plus ancien au plus recent. */
    List<CommentaireResponse> lister(Long leconId, String emailUtilisateur);

    /** Supprime un commentaire et ses reponses. Seul son auteur en a le droit. */
    void supprimer(Long leconId, Long commentaireId, String emailUtilisateur);
}
