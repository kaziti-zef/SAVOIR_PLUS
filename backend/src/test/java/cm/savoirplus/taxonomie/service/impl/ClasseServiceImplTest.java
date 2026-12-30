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

    private static final Classe SIXIEME = classe(1L, "6E", "6e", new SystemeEducatif(1L, "Francophone"));
    private static final Classe FORM_1 = classe(11L, "F1", "Form 1", new SystemeEducatif(2L, "Anglophone"));

    @Mock
    private ClasseRepository classes;
    @InjectMocks
    private ClasseServiceImpl service;

    @Test
    void listeLesClassesAvecLeurSysteme() {
        when(classes.listerAvecSysteme()).thenReturn(List.of(SIXIEME, FORM_1));

        assertThat(service.lister()).containsExactly(
                new ClasseResponse(1L, "6e", 1L, "Francophone"),
                new ClasseResponse(11L, "Form 1", 2L, "Anglophone"));
    }

    @Test
    void trouveUneClasse() {
        when(classes.findById(1L)).thenReturn(Optional.of(SIXIEME));

        assertThat(service.trouver(1L)).isSameAs(SIXIEME);
    }

    @Test
    void refuseUneClasseInconnue() {
        when(classes.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.trouver(99L))
                .isInstanceOf(RessourceIntrouvableException.class);
    }

    private static Classe classe(Long id, String code, String nom, SystemeEducatif systeme) {
        TypeEnseignement type = new TypeEnseignement(1L, "ESG", "Enseignement secondaire général", systeme);
        return new Classe(id, code, nom, 1, new Cycle(1L, "Premier cycle", 1, type));
    }
}
