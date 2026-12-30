package cm.savoirplus.interaction.service.impl;

import cm.savoirplus.commun.erreur.AccesRefuseException;
import cm.savoirplus.commun.erreur.RessourceIntrouvableException;
import cm.savoirplus.interaction.dto.CommentaireResponse;
import cm.savoirplus.interaction.entity.Commentaire;
import cm.savoirplus.interaction.entity.StatutCommentaire;
import cm.savoirplus.interaction.repository.CommentaireRepository;
import cm.savoirplus.interaction.service.CommentaireService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CommentaireServiceImpl implements CommentaireService {

    private final CommentaireRepository commentaires;

    public CommentaireServiceImpl(CommentaireRepository commentaires) {
        this.commentaires = commentaires;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommentaireResponse> lister(Long leconId, String emailUtilisateur) {
        Long utilisateurId = trouverUtilisateur(emailUtilisateur);
        // Meme reponse pour une lecon absente, en brouillon ou d'une autre classe : on ne revele rien.
        if (!commentaires.leconAccessible(leconId, utilisateurId)) {
            throw new RessourceIntrouvableException("Cette leçon n'existe pas.");
        }
        return commentaires.listerVisibles(leconId).stream()
                .map(c -> CommentaireResponse.depuis(c, utilisateurId))
                .toList();
    }

    @Override
    @Transactional
    public void supprimer(Long leconId, Long commentaireId, String emailUtilisateur) {
        // Un commentaire masque est introuvable : son auteur ne peut pas effacer la trace de la moderation.
        Commentaire commentaire = commentaires
                .findByIdAndLeconIdAndStatut(commentaireId, leconId, StatutCommentaire.VISIBLE)
                .orElseThrow(() -> new RessourceIntrouvableException("Ce commentaire n'existe pas."));
        if (!commentaire.getAuteurId().equals(trouverUtilisateur(emailUtilisateur))) {
            throw new AccesRefuseException("Vous ne pouvez supprimer que vos propres commentaires.");
        }
        commentaires.delete(commentaire); // la base supprime les reponses (ON DELETE CASCADE)
    }

    private Long trouverUtilisateur(String email) {
        return commentaires.trouverIdUtilisateur(email)
                .orElseThrow(() -> new RessourceIntrouvableException("Cet utilisateur n'existe pas."));
    }
}
