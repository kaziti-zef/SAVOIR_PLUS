package cm.savoirplus.taxonomie.dto;

import cm.savoirplus.taxonomie.entity.Classe;
import cm.savoirplus.taxonomie.entity.SystemeEducatif;

public record ClasseResponse(Long id, String name, Long systemId, String systemName) {
    public static ClasseResponse depuis(Classe c){
        SystemeEducatif systeme = c.getCycle().getTypeEnseignement().getSysteme();
        return new ClasseResponse(c.getId(), c.getNom(), systeme.getId(), systeme.getNom());
    }
}
