package cm.savoirplus.taxonomie.dto;

import cm.savoirplus.taxonomie.entity.Matiere;

/** Ce que le back renvoie. */
public record MatiereResponse(Long id, String nom, String code, Long systemeId) {

    public static MatiereResponse depuis(Matiere m) {
        return new MatiereResponse(m.getId(), m.getNom(), m.getCode(), m.getSysteme().getId());
    }
}
