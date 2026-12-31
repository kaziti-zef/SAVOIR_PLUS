package cm.savoirplus.utilisateur.dto;

import cm.savoirplus.utilisateur.repository.LoginAccount;

/** Ce que le front affiche de l'utilisateur connecte. Jamais l'empreinte du mot de passe. */
public record LoggedInUserResponse(Long id, String lastName, String firstName, String role) {

    public static LoggedInUserResponse from(LoginAccount account) {
        return new LoggedInUserResponse(account.getId(), account.getLastName(), account.getFirstName(), account.getRole());
    }
}
