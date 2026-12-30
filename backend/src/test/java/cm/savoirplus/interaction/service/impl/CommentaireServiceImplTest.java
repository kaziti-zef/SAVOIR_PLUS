package cm.savoirplus.interaction.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import cm.savoirplus.commun.erreur.AccesRefuseException;
import cm.savoirplus.commun.erreur.RessourceIntrouvableException;
import cm.savoirplus.interaction.dto.CommentaireResponse;
import cm.savoirplus.interaction.entity.Commentaire;
import cm.savoirplus.interaction.entity.StatutCommentaire;
import cm.savoirplus.interaction.repository.CommentaireAvecAuteur;
import cm.savoirplus.interaction.repository.CommentaireRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/** Teste les regles sans base de donnees : le repository est un faux (mock). */
@ExtendWith(MockitoExtension.class)
class CommentaireServiceImplTest {

    private static final String EMAIL = "eleve@savoirplus.test";
    private static final Long MOI = 2L;
    private static final Long UN_AUTRE = 3L;
    private static final Long LECON = 4L;

    @Mock
    private CommentaireRepository commentaires;
    @InjectMocks
    private CommentaireServiceImpl service;

    @Test
    void supprimeMonCommentaire() {
        Commentaire leMien = commentaireDe(MOI, null);
        when(commentaires.trouverIdUtilisateur(EMAIL)).thenReturn(Optional.of(MOI));

        service.supprimer(LECON, 1L, EMAIL);

        verify(commentaires).delete(leMien);
    }

    @Test
    void supprimeMaReponse() {
        Commentaire maReponse = commentaireDe(MOI, 9L);
        when(commentaires.trouverIdUtilisateur(EMAIL)).thenReturn(Optional.of(MOI));

        service.supprimer(LECON, 1L, EMAIL);

        verify(commentaires).delete(maReponse);
    }

    @Test
    void refuseLeCommentaireDUnAutre() {
        commentaireDe(UN_AUTRE, null);
        when(commentaires.trouverIdUtilisateur(EMAIL)).thenReturn(Optional.of(MOI));

        assertThatThrownBy(() -> service.supprimer(LECON, 1L, EMAIL)).isInstanceOf(AccesRefuseException.class);
        verify(commentaires, never()).delete(any());
    }

    @Test
    void refuseUnCommentaireAbsentOuMasque() {
        when(commentaires.findByIdAndLeconIdAndStatut(1L, LECON, StatutCommentaire.VISIBLE))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.supprimer(LECON, 1L, EMAIL))
                .isInstanceOf(RessourceIntrouvableException.class);
        verify(commentaires, never()).delete(any());
    }

    @Test
    void indiqueQuelsCommentairesSontLesMiens() {
        CommentaireAvecAuteur leMien = affiche(MOI);
        CommentaireAvecAuteur leSien = affiche(UN_AUTRE);
        when(commentaires.trouverIdUtilisateur(EMAIL)).thenReturn(Optional.of(MOI));
        when(commentaires.leconAccessible(LECON, MOI)).thenReturn(true);
        when(commentaires.listerVisibles(LECON)).thenReturn(List.of(leMien, leSien));

        assertThat(service.lister(LECON, EMAIL)).extracting(CommentaireResponse::estAuteur)
                .containsExactly(true, false);
    }

    @Test
    void refuseDeListerUneLeconInaccessible() {
        when(commentaires.trouverIdUtilisateur(EMAIL)).thenReturn(Optional.of(MOI));
        when(commentaires.leconAccessible(LECON, MOI)).thenReturn(false);

        assertThatThrownBy(() -> service.lister(LECON, EMAIL)).isInstanceOf(RessourceIntrouvableException.class);
        verify(commentaires, never()).listerVisibles(any());
    }

    private Commentaire commentaireDe(Long auteurId, Long parentId) {
        Commentaire commentaire = new Commentaire("Bonjour", auteurId, LECON, parentId);
        when(commentaires.findByIdAndLeconIdAndStatut(1L, LECON, StatutCommentaire.VISIBLE))
                .thenReturn(Optional.of(commentaire));
        return commentaire;
    }

    private static CommentaireAvecAuteur affiche(Long auteurId) {
        CommentaireAvecAuteur commentaire = mock(CommentaireAvecAuteur.class);
        when(commentaire.getAuteurId()).thenReturn(auteurId);
        return commentaire;
    }
}
