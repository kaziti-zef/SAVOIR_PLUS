package cm.savoirplus.utilisateur.controller;

import cm.savoirplus.utilisateur.dto.EleveResponse;
import cm.savoirplus.utilisateur.dto.InscriptionRequest;
import cm.savoirplus.utilisateur.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/api/auth/inscription")
    @ResponseStatus(HttpStatus.CREATED)
    public EleveResponse inscrire(@Valid @RequestBody InscriptionRequest demande) {
        return authService.inscrire(demande);
    }
}