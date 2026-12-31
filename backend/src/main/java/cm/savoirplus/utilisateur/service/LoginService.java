package cm.savoirplus.utilisateur.service;

import cm.savoirplus.utilisateur.dto.LoginRequest;
import cm.savoirplus.utilisateur.dto.LoginResponse;

public interface LoginService {

    /** Verifie les identifiants et cree le jeton de la session. */
    LoginResponse login(LoginRequest request);
}
