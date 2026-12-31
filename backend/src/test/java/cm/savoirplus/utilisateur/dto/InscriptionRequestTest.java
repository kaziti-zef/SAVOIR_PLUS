package cm.savoirplus.utilisateur.dto;

import static org.assertj.core.api.Assertions.assertThat;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** Teste les annotations de InscriptionRequest : quels champs sont refuses, sans demarrer Spring. */
class InscriptionRequestTest {

    private static ValidatorFactory fabrique;
    private static Validator validateur;

    @BeforeAll
    static void ouvrir() {
        fabrique = Validation.buildDefaultValidatorFactory();
        validateur = fabrique.getValidator();
    }

    @AfterAll
    static void fermer() {
        fabrique.close();
    }

    @Test
    void accepteUneDemandeValide() {
        assertThat(champsRefuses(demande("lea@test.cm", "699000000", "Secret123"))).isEmpty();
    }

    @Test
    void exigeTousLesChamps() {
        assertThat(champsRefuses(new InscriptionRequest(null, null, null, null, null, null)))
                .containsExactlyInAnyOrder("lastName", "firstName", "email", "phone", "password", "classId");
    }

    @Test
    void refuseLesChampsRemplisDEspaces() {
        assertThat(champsRefuses(new InscriptionRequest("  ", "  ", "  ", "  ", "          ", 1L)))
                .containsExactlyInAnyOrder("lastName", "firstName", "email", "phone", "password");
    }

    @Test
    void refuseUnEmailMalForme() {
        assertThat(champsRefuses(demande("lea.test.cm", "699000000", "Secret123"))).containsExactly("email");
    }

    @Test
    void refuseUnMotDePasseTropCourt() {
        assertThat(champsRefuses(demande("lea@test.cm", "699000000", "a".repeat(7)))).containsExactly("password");
        assertThat(champsRefuses(demande("lea@test.cm", "699000000", "a".repeat(8)))).isEmpty();
    }

    /** Au-dela de 72 octets, BCrypt refuse de hacher : sans cette limite, le serveur plante. */
    @Test
    void refuseUnMotDePasseTropLong() {
        assertThat(champsRefuses(demande("lea@test.cm", "699000000", "a".repeat(72)))).isEmpty();
        assertThat(champsRefuses(demande("lea@test.cm", "699000000", "a".repeat(73)))).containsExactly("password");
    }

    /** Les limites sont celles des colonnes de la table utilisateur. */
    @Test
    void refuseCeQuiDepasseLaTailleDesColonnes() {
        assertThat(champsRefuses(new InscriptionRequest(
                "a".repeat(101), "a".repeat(101), "lea@test.cm", "6".repeat(21), "Secret123", 1L)))
                .containsExactlyInAnyOrder("lastName", "firstName", "phone");
    }

    private static InscriptionRequest demande(String email, String telephone, String motDePasse) {
        return new InscriptionRequest("Kamga", "Léa", email, telephone, motDePasse, 1L);
    }

    private static Set<String> champsRefuses(InscriptionRequest demande) {
        return validateur.validate(demande).stream()
                .map(erreur -> erreur.getPropertyPath().toString())
                .collect(Collectors.toSet());
    }
}
