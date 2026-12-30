package cm.savoirplus.interaction.service;

import cm.savoirplus.interaction.dto.CommentaireRequest;
import cm.savoirplus.interaction.dto.CommentaireResponse;
import java.util.List;

public interface CommentaireService {

    /** Les commentaires visibles d'une lecon et leurs reponses, du plus ancien au plus recent. */
    List<CommentaireResponse> lister(Long leconId);

    CommentaireResponse ajouter(Long leconId, CommentaireRequest demande, String emailAuteur);
}
