package cm.savoirplus.interaction.service.impl;

import cm.savoirplus.commun.erreur.RessourceIntrouvableException;
import cm.savoirplus.interaction.dto.CommentaireRequest;
import cm.savoirplus.interaction.dto.CommentaireResponse;
import cm.savoirplus.interaction.entity.Commentaire;
import cm.savoirplus.interaction.entity.StatutCommentaire;
import cm.savoirplus.interaction.repository.CommentaireRepository;
import cm.savoirplus.interaction.service.CommentaireService;
import cm.savoirplus.lecon.entity.Lecon;
import cm.savoirplus.lecon.repository.LeconRepository;
import cm.savoirplus.utilisateur.entity.Utilisateur;
import cm.savoirplus.utilisateur.repository.UtilisateurRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CommentaireServiceImpl implements CommentaireService {

    private final CommentaireRepository commentaires;
    private final LeconRepository lecons;
    private final UtilisateurRepository utilisateurs;

    public CommentaireServiceImpl(CommentaireRepository commentaires, LeconRepository lecons,
                                  UtilisateurRepository utilisateurs) {
        this.commentaires = commentaires;
        this.lecons = lecons;
        this.utilisateurs = utilisateurs;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommentaireResponse> lister(Long leconId) {
        Lecon lecon = trouverLecon(leconId);
        return commentaires
                .findByLeconIdAndStatutOrderByDateCreationAscIdAsc(lecon.getId(), StatutCommentaire.VISIBLE)
                .stream().map(CommentaireResponse::depuis).toList();
    }

    @Override
    @Transactional
    public CommentaireResponse ajouter(Long leconId, CommentaireRequest demande, String emailAuteur) {
        Lecon lecon = trouverLecon(leconId);
        Utilisateur auteur = utilisateurs.findByEmailIgnoreCase(emailAuteur)
                .orElseThrow(() -> new RessourceIntrouvableException("Cet utilisateur n'existe pas."));
        Commentaire parent = demande.parentId() == null ? null : trouverParent(demande.parentId(), leconId);
        return CommentaireResponse.depuis(
                commentaires.save(new Commentaire(demande.contenu(), auteur, lecon, parent)));
    }

    private Lecon trouverLecon(Long leconId) {
        return lecons.findById(leconId)
                .orElseThrow(() -> new RessourceIntrouvableException("Cette leçon n'existe pas."));
    }

    private Commentaire trouverParent(Long parentId, Long leconId) {
        return commentaires.findByIdAndLeconId(parentId, leconId)
                .orElseThrow(() -> new RessourceIntrouvableException(
                        "Le commentaire auquel vous répondez n'existe pas dans cette leçon."));
    }
}
