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
    private MatiereRepository subjects;
    @Mock
    private SystemeEducatifRepository systems;
    @InjectMocks
    private MatiereServiceImpl service;

    @Test
    void createsASubject() {
        when(systems.findById(1L)).thenReturn(Optional.of(FRANCOPHONE));
        when(subjects.save(any(Matiere.class))).thenAnswer(invocation -> invocation.getArgument(0));

        MatiereResponse response = service.create(new MatiereRequest("Histoire", "HIST", 1L));

        assertThat(response.name()).isEqualTo("Histoire");
        assertThat(response.systemId()).isEqualTo(1L);
    }

    @Test
    void rejectsAnUnknownSystem() {
        when(systems.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.create(new MatiereRequest("Histoire", "HIST", 99L)))
                .isInstanceOf(RessourceIntrouvableException.class);
        verify(subjects, never()).save(any());
    }

    @Test
    void rejectsACodeAlreadyInUse() {
        when(systems.findById(1L)).thenReturn(Optional.of(FRANCOPHONE));
        when(subjects.existsBySystemIdAndCode(1L, "MATH")).thenReturn(true);

        assertThatThrownBy(() -> service.create(new MatiereRequest("Maths", "MATH", 1L)))
                .isInstanceOf(RegleMetierException.class);
        verify(subjects, never()).save(any());
    }
}
