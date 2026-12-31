package cm.savoirplus.utilisateur.dto;

import java.time.Instant;

/** Le jeton a joindre aux requetes suivantes, et a qui il appartient. */
public record LoginResponse(String token, Instant expiresAt, LoggedInUserResponse user) {
}
