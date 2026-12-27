package cm.savoirplus.commun.erreur;

/** L'element demande n'existe pas : reponse 404. */
public class RessourceIntrouvableException extends RuntimeException {

    public RessourceIntrouvableException(String message) {
        super(message);
    }
}
