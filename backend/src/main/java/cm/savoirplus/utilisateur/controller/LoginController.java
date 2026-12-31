package cm.savoirplus.utilisateur.controller;

import cm.savoirplus.utilisateur.dto.LoginRequest;
import cm.savoirplus.utilisateur.dto.LoginResponse;
import cm.savoirplus.utilisateur.service.LoginService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    /** Sous /api/auth : SecurityConfig laisse passer tout le monde. */
    @PostMapping("/api/auth/connexion")
    LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return loginService.login(request);
    }
}
