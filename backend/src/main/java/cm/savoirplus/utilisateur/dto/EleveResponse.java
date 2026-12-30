package cm.savoirplus.utilisateur.dto;

import cm.savoirplus.utilisateur.entity.Eleve;

/** Ce que le serveur renvoie apres l'inscription, sans mot de passe. */
public record EleveResponse(
        Long id,
        String lastName,
        String firstName,
        String email,
        String phone,
        Long classId,
        String className) {

    public static EleveResponse from(Eleve e) {
        return new EleveResponse(
                e.getId(),
                e.getLastName(),
                e.getFirstName(),
                e.getEmail(),
                e.getPhone(),
                e.getSchoolClass().getId(),
                e.getSchoolClass().getName());
    }
}