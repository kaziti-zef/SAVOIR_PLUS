package cm.savoirplus.utilisateur.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import cm.savoirplus.commun.erreur.RegleMetierException;
import cm.savoirplus.commun.erreur.RessourceIntrouvableException;
import cm.savoirplus.taxonomie.entity.Classe;
import cm.savoirplus.taxonomie.entity.Cycle;
import cm.savoirplus.taxonomie.entity.SystemeEducatif;
import cm.savoirplus.taxonomie.entity.TypeEnseignement;
import cm.savoirplus.taxonomie.service.ClasseService;
import cm.savoirplus.utilisateur.dto.EleveResponse;
import cm.savoirplus.utilisateur.dto.InscriptionRequest;
import cm.savoirplus.utilisateur.entity.Eleve;
import cm.savoirplus.utilisateur.repository.UtilisateurRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/** Teste les regles de l'inscription sans base de donnees. Seul l'encodeur de mot de passe est un vrai. */
@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    private static final String PASSWORD = "Secret123";
    private static final Classe GRADE_6 = new Classe(1L, "6E", "6e", 1,
            new Cycle(1L, "Premier cycle", 1,
                    new TypeEnseignement(1L, "ESG", "Enseignement secondaire général",
                            new SystemeEducatif(1L, "Francophone"))));

    @Mock
    private UtilisateurRepository users;
    @Mock
    private ClasseService classes;
    @Spy
    private PasswordEncoder encoder = new BCryptPasswordEncoder();
    @InjectMocks
    private AuthServiceImpl service;

    @Test
    void registersAStudentInTheirClass() {
        prepareAValidRegistration();

        EleveResponse response = service.register(request(1L));

        assertThat(response.lastName()).isEqualTo("Kamga");
        assertThat(response.firstName()).isEqualTo("Léa");
        assertThat(response.email()).isEqualTo("lea@test.cm");
        assertThat(response.phone()).isEqualTo("699000000");
        assertThat(response.classId()).isEqualTo(1L);
        assertThat(response.className()).isEqualTo("6e");
    }

    @Test
    void storesAHashedPassword() {
        prepareAValidRegistration();

        service.register(request(1L));

        ArgumentCaptor<Eleve> saved = ArgumentCaptor.forClass(Eleve.class);
        verify(users).save(saved.capture());
        String passwordHash = saved.getValue().getPasswordHash();
        assertThat(passwordHash).isNotEqualTo(PASSWORD);
        assertThat(encoder.matches(PASSWORD, passwordHash)).isTrue();
    }

    @Test
    void rejectsAnUnknownClass() {
        when(classes.findById(99L)).thenThrow(new RessourceIntrouvableException("This class does not exist."));

        assertThatThrownBy(() -> service.register(request(99L)))
                .isInstanceOf(RessourceIntrouvableException.class);
        verify(users, never()).save(any());
    }

    @Test
    void rejectsAnEmailAlreadyInUse() {
        // lenient : le test passe que l'on verifie la classe avant ou apres l'e-mail
        lenient().when(classes.findById(1L)).thenReturn(GRADE_6);
        when(users.existsByEmailIgnoreCase("lea@test.cm")).thenReturn(true);

        assertThatThrownBy(() -> service.register(request(1L)))
                .isInstanceOf(RegleMetierException.class);
        verify(users, never()).save(any());
    }

    private void prepareAValidRegistration() {
        when(classes.findById(1L)).thenReturn(GRADE_6);
        when(users.save(any(Eleve.class))).thenAnswer(invocation -> invocation.getArgument(0));
    }

    private static InscriptionRequest request(Long classId) {
        return new InscriptionRequest("Kamga", "Léa", "lea@test.cm", "699000000", PASSWORD, classId);
    }
}
