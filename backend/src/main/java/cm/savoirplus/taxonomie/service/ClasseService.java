package cm.savoirplus.taxonomie.service;

import cm.savoirplus.taxonomie.dto.ClasseResponse;
import cm.savoirplus.taxonomie.entity.Classe;
import java.util.List;

public interface ClasseService {

    /** Toutes les classes, avec leur systeme educatif. */
    List<ClasseResponse> lister();

    /** Lance RessourceIntrouvableException si la classe n'existe pas. */
    Classe trouver(Long id);
}