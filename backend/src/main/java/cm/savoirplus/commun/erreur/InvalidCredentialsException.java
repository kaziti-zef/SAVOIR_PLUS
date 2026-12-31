package cm.savoirplus.commun.erreur;

/** E-mail ou mot de passe faux, sans dire lequel : reponse 401. */
public class InvalidCredentialsException extends RuntimeException {

    public InvalidCredentialsException() {
        super("E-mail ou mot de passe incorrect.");
    }
}
