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

    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void open() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void close() {
        factory.close();
    }

    @Test
    void acceptsAValidRequest() {
        assertThat(rejectedFields(request("lea@test.cm", "699000000", "Secret123"))).isEmpty();
    }

    @Test
    void requiresAllFields() {
        assertThat(rejectedFields(new InscriptionRequest(null, null, null, null, null, null)))
                .containsExactlyInAnyOrder("lastName", "firstName", "email", "phone", "password", "classId");
    }

    @Test
    void rejectsBlankFields() {
        assertThat(rejectedFields(new InscriptionRequest("  ", "  ", "  ", "  ", "          ", 1L)))
                .containsExactlyInAnyOrder("lastName", "firstName", "email", "phone", "password");
    }

    @Test
    void rejectsAMalformedEmail() {
        assertThat(rejectedFields(request("lea.test.cm", "699000000", "Secret123"))).containsExactly("email");
    }

    @Test
    void rejectsATooShortPassword() {
        assertThat(rejectedFields(request("lea@test.cm", "699000000", "a".repeat(7)))).containsExactly("password");
        assertThat(rejectedFields(request("lea@test.cm", "699000000", "a".repeat(8)))).isEmpty();
    }

    /** Au-dela de 72 octets, BCrypt refuse de hacher : sans cette limite, le serveur plante. */
    @Test
    void rejectsATooLongPassword() {
        assertThat(rejectedFields(request("lea@test.cm", "699000000", "a".repeat(72)))).isEmpty();
        assertThat(rejectedFields(request("lea@test.cm", "699000000", "a".repeat(73)))).containsExactly("password");
    }

    /** Les limites sont celles des colonnes de la table utilisateur. */
    @Test
    void rejectsValuesLongerThanTheColumns() {
        assertThat(rejectedFields(new InscriptionRequest(
                "a".repeat(101), "a".repeat(101), "lea@test.cm", "6".repeat(21), "Secret123", 1L)))
                .containsExactlyInAnyOrder("lastName", "firstName", "phone");
    }

    private static InscriptionRequest request(String email, String phone, String password) {
        return new InscriptionRequest("Kamga", "Léa", email, phone, password, 1L);
    }

    private static Set<String> rejectedFields(InscriptionRequest request) {
        return validator.validate(request).stream()
                .map(violation -> violation.getPropertyPath().toString())
                .collect(Collectors.toSet());
    }
}
