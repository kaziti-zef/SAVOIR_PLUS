package cm.savoirplus.taxonomie.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import cm.savoirplus.commun.erreur.RegleMetierException;
import cm.savoirplus.commun.erreur.RessourceIntrouvableException;
import cm.savoirplus.taxonomie.dto.MatiereRequest;
import cm.savoirplus.taxonomie.dto.MatiereResponse;
import cm.savoirplus.taxonomie.entity.Matiere;
import cm.savoirplus.taxonomie.entity.SystemeEducatif;
import cm.savoirplus.taxonomie.repository.MatiereRepository;
import cm.savoirplus.taxonomie.repository.SystemeEducatifRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/** Teste les regles sans base de donnees : les repositories sont des faux (mocks). */
@ExtendWith(MockitoExtension.class)
class MatiereServiceImplTest {

    private static final SystemeEducatif FRANCOPHONE = new SystemeEducatif(1L, "Francophone");

    @Mock
    private MatiereRepository matieres;
    @Mock
    private SystemeEducatifRepository systemes;
    @InjectMocks
    private MatiereServiceImpl service;

    @Test
    void creeUneMatiere() {
        when(systemes.findById(1L)).thenReturn(Optional.of(FRANCOPHONE));
        when(matieres.save(any(Matiere.class))).thenAnswer(appel -> appel.getArgument(0));

        MatiereResponse reponse = service.creer(new MatiereRequest("Histoire", "HIST", 1L));

        assertThat(reponse.nom()).isEqualTo("Histoire");
        assertThat(reponse.systemeId()).isEqualTo(1L);
    }

    @Test
    void refuseUnSystemeInconnu() {
        when(systemes.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.creer(new MatiereRequest("Histoire", "HIST", 99L)))
                .isInstanceOf(RessourceIntrouvableException.class);
        verify(matieres, never()).save(any());
    }

    @Test
    void refuseUnCodeDejaUtilise() {
        when(systemes.findById(1L)).thenReturn(Optional.of(FRANCOPHONE));
        when(matieres.existsBySystemeIdAndCode(1L, "MATH")).thenReturn(true);

        assertThatThrownBy(() -> service.creer(new MatiereRequest("Maths", "MATH", 1L)))
                .isInstanceOf(RegleMetierException.class);
        verify(matieres, never()).save(any());
    }
}
