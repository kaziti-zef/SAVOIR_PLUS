package cm.savoirplus.commun.erreur;

/** Trop d'echecs de connexion de suite : reponse 429. */
public class TooManyAttemptsException extends RuntimeException {

    public TooManyAttemptsException(long minutes) {
        super("Trop de tentatives. Réessayez dans " + minutes + (minutes > 1 ? " minutes." : " minute."));
    }
}
