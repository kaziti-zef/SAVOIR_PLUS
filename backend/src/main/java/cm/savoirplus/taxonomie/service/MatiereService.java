package cm.savoirplus.taxonomie.service;

import cm.savoirplus.taxonomie.dto.MatiereRequest;
import cm.savoirplus.taxonomie.dto.MatiereResponse;
import java.util.List;

public interface MatiereService {

    /** Les matieres par ordre alphabetique, d'un seul systeme educatif si systemeId est fourni. */
    List<MatiereResponse> lister(Long systemeId);

    MatiereResponse creer(MatiereRequest demande);
}
