package cm.savoirplus.commun.erreur;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** Transforme les exceptions des services en reponses claires pour le front. */
@RestControllerAdvice
public class GestionErreurs {

    @ExceptionHandler(RessourceIntrouvableException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    ErreurResponse introuvable(RessourceIntrouvableException e) {
        return new ErreurResponse(e.getMessage(), Map.of());
    }

    @ExceptionHandler(RegleMetierException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    ErreurResponse regleMetier(RegleMetierException e) {
        return new ErreurResponse(e.getMessage(), Map.of());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    ErreurResponse champsInvalides(MethodArgumentNotValidException e) {
        Map<String, String> champs = new LinkedHashMap<>();
        e.getBindingResult().getFieldErrors()
                .forEach(f -> champs.putIfAbsent(f.getField(), f.getDefaultMessage()));
        return new ErreurResponse("Certains champs sont invalides.", champs);
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    ErreurResponse invalidCredentials(InvalidCredentialsException e) {
        return new ErreurResponse(e.getMessage(), Map.of());
    }

    @ExceptionHandler(AccountDisabledException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    ErreurResponse accountDisabled(AccountDisabledException e) {
        return new ErreurResponse(e.getMessage(), Map.of());
    }

    @ExceptionHandler(TooManyAttemptsException.class)
    @ResponseStatus(HttpStatus.TOO_MANY_REQUESTS)
    ErreurResponse tooManyAttempts(TooManyAttemptsException e) {
        return new ErreurResponse(e.getMessage(), Map.of());
    }
}
