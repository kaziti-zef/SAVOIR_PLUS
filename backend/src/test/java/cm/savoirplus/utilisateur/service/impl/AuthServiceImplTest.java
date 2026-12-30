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

    private static final String MOT_DE_PASSE = "Secret123";
    private static final Classe SIXIEME = new Classe(1L, "6E", "6e", 1,
            new Cycle(1L, "Premier cycle", 1,
                    new TypeEnseignement(1L, "ESG", "Enseignement secondaire général",
                            new SystemeEducatif(1L, "Francophone"))));

    @Mock
    private UtilisateurRepository utilisateurs;
    @Mock
    private ClasseService classes;
    @Spy
    private PasswordEncoder encodeur = new BCryptPasswordEncoder();
    @InjectMocks
    private AuthServiceImpl service;

    @Test
    void inscritUnEleveDansSaClasse() {
        preparerUneInscriptionValide();

        EleveResponse reponse = service.inscrire(demande(1L));

        assertThat(reponse.nom()).isEqualTo("Kamga");
        assertThat(reponse.prenom()).isEqualTo("Léa");
        assertThat(reponse.email()).isEqualTo("lea@test.cm");
        assertThat(reponse.telephone()).isEqualTo("699000000");
        assertThat(reponse.classeId()).isEqualTo(1L);
        assertThat(reponse.classeNom()).isEqualTo("6e");
    }

    @Test
    void enregistreUnMotDePasseHache() {
        preparerUneInscriptionValide();

        service.inscrire(demande(1L));

        ArgumentCaptor<Eleve> enregistre = ArgumentCaptor.forClass(Eleve.class);
        verify(utilisateurs).save(enregistre.capture());
        String hache = enregistre.getValue().getMotDePasseHache();
        assertThat(hache).isNotEqualTo(MOT_DE_PASSE);
        assertThat(encodeur.matches(MOT_DE_PASSE, hache)).isTrue();
    }

    @Test
    void refuseUneClasseInconnue() {
        when(classes.trouver(99L)).thenThrow(new RessourceIntrouvableException("Cette classe n'existe pas."));

        assertThatThrownBy(() -> service.inscrire(demande(99L)))
                .isInstanceOf(RessourceIntrouvableException.class);
        verify(utilisateurs, never()).save(any());
    }

    @Test
    void refuseUnEmailDejaUtilise() {
        // lenient : le test passe que l'on verifie la classe avant ou apres l'e-mail
        lenient().when(classes.trouver(1L)).thenReturn(SIXIEME);
        when(utilisateurs.existsByEmailIgnoreCase("lea@test.cm")).thenReturn(true);

        assertThatThrownBy(() -> service.inscrire(demande(1L)))
                .isInstanceOf(RegleMetierException.class);
        verify(utilisateurs, never()).save(any());
    }

    private void preparerUneInscriptionValide() {
        when(classes.trouver(1L)).thenReturn(SIXIEME);
        when(utilisateurs.save(any(Eleve.class))).thenAnswer(appel -> appel.getArgument(0));
    }

    private static InscriptionRequest demande(Long classeId) {
        return new InscriptionRequest("Kamga", "Léa", "lea@test.cm", "699000000", MOT_DE_PASSE, classeId);
    }
}
