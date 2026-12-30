package cm.savoirplus.commun.erreur;

import java.util.Map;

/** Format unique des erreurs. "fields" associe un champ du formulaire a son message. */
public record ErreurResponse(String message, Map<String, String> fields) {
}
