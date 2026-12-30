package cm.savoirplus.taxonomie.dto;

import cm.savoirplus.taxonomie.entity.Matiere;

/** Ce que le back renvoie. */
public record MatiereResponse(Long id, String name, String code, Long systemId) {

    public static MatiereResponse from(Matiere m) {
        return new MatiereResponse(m.getId(), m.getName(), m.getCode(), m.getSystem().getId());
    }
}
