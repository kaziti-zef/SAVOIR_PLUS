package cm.savoirplus.utilisateur.repository;

/** Ce qu'il faut savoir d'un compte pour le connecter. */
public interface LoginAccount {

    Long getId();

    String getLastName();

    String getFirstName();

    String getEmail();

    String getRole();

    String getPasswordHash();

    Boolean getActive();
}
