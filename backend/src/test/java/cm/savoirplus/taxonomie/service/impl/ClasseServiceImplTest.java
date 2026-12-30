package cm.savoirplus.taxonomie.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

import cm.savoirplus.commun.erreur.RessourceIntrouvableException;
import cm.savoirplus.taxonomie.dto.ClasseResponse;
import cm.savoirplus.taxonomie.entity.Classe;
import cm.savoirplus.taxonomie.entity.Cycle;
import cm.savoirplus.taxonomie.entity.SystemeEducatif;
import cm.savoirplus.taxonomie.entity.TypeEnseignement;
import cm.savoirplus.taxonomie.repository.ClasseRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/** Teste les regles sans base de donnees : le repository est un faux (mock). */
@ExtendWith(MockitoExtension.class)
class ClasseServiceImplTest {

    private static final Classe GRADE_6 = schoolClass(1L, "6E", "6e", new SystemeEducatif(1L, "Francophone"));
    private static final Classe FORM_1 = schoolClass(11L, "F1", "Form 1", new SystemeEducatif(2L, "Anglophone"));

    @Mock
    private ClasseRepository classes;
    @InjectMocks
    private ClasseServiceImpl service;

    @Test
    void listsClassesWithTheirSystem() {
        when(classes.findAllWithSystem()).thenReturn(List.of(GRADE_6, FORM_1));

        assertThat(service.list()).containsExactly(
                new ClasseResponse(1L, "6e", 1L, "Francophone"),
                new ClasseResponse(11L, "Form 1", 2L, "Anglophone"));
    }

    @Test
    void findsAClass() {
        when(classes.findById(1L)).thenReturn(Optional.of(GRADE_6));

        assertThat(service.findById(1L)).isSameAs(GRADE_6);
    }

    @Test
    void rejectsAnUnknownClass() {
        when(classes.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(99L))
                .isInstanceOf(RessourceIntrouvableException.class);
    }

    private static Classe schoolClass(Long id, String code, String name, SystemeEducatif system) {
        TypeEnseignement type = new TypeEnseignement(1L, "ESG", "Enseignement secondaire général", system);
        return new Classe(id, code, name, 1, new Cycle(1L, "Premier cycle", 1, type));
    }
}
