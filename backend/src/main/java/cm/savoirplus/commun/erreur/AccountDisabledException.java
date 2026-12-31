package cm.savoirplus.commun.erreur;

/** Le mot de passe est bon mais le compte est desactive : reponse 403. */
public class AccountDisabledException extends RuntimeException {

    public AccountDisabledException() {
        super("Votre compte est désactivé.");
    }
}
