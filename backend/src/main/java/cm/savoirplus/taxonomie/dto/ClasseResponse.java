package cm.savoirplus.taxonomie.dto;

import cm.savoirplus.taxonomie.entity.Classe;
import cm.savoirplus.taxonomie.entity.SystemeEducatif;

public record ClasseResponse(Long id, String name, Long systemId, String systemName) {
    public static ClasseResponse from(Classe c){
        SystemeEducatif system = c.getCycle().getEducationType().getSystem();
        return new ClasseResponse(c.getId(), c.getName(), system.getId(), system.getName());
    }
}
