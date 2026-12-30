package cm.savoirplus.commun.erreur;

/** L'utilisateur est identifie mais n'a pas le droit de faire cette action : reponse 403. */
public class AccesRefuseException extends RuntimeException {

    public AccesRefuseException(String message) {
        super(message);
    }
}
