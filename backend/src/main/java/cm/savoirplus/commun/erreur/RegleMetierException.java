package cm.savoirplus.commun.erreur;

/** La demande est bien formee mais contredit une regle de l'application : reponse 409. */
public class RegleMetierException extends RuntimeException {

    public RegleMetierException(String message) {
        super(message);
    }
}
