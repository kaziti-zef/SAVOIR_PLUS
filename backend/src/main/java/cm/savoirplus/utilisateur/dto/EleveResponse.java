package cm.savoirplus.utilisateur.dto;

import cm.savoirplus.utilisateur.entity.Eleve;

/** Ce que le serveur renvoie apres l'inscription, sans mot de passe. */
public record EleveResponse(
        Long id,
        String nom,
        String prenom,
        String email,
        String telephone,
        Long classeId,
        String classeNom) {

    public static EleveResponse depuis(Eleve e) {
        return new EleveResponse(
                e.getId(),
                e.getNom(),
                e.getPrenom(),
                e.getEmail(),
                e.getTelephone(),
                e.getClasse().getId(),
                e.getClasse().getNom());
    }
}