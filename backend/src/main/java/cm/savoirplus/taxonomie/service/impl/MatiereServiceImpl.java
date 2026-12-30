package cm.savoirplus.taxonomie.service.impl;

import cm.savoirplus.commun.erreur.RegleMetierException;
import cm.savoirplus.commun.erreur.RessourceIntrouvableException;
import cm.savoirplus.taxonomie.dto.MatiereRequest;
import cm.savoirplus.taxonomie.dto.MatiereResponse;
import cm.savoirplus.taxonomie.entity.Matiere;
import cm.savoirplus.taxonomie.entity.SystemeEducatif;
import cm.savoirplus.taxonomie.repository.MatiereRepository;
import cm.savoirplus.taxonomie.repository.SystemeEducatifRepository;
import cm.savoirplus.taxonomie.service.MatiereService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MatiereServiceImpl implements MatiereService {

    private final MatiereRepository matieres;
    private final SystemeEducatifRepository systemes;

    public MatiereServiceImpl(MatiereRepository matieres, SystemeEducatifRepository systemes) {
        this.matieres = matieres;
        this.systemes = systemes;
    }

    @Override
    @Transactional(readOnly = true)
    public List<MatiereResponse> lister(Long systemeId) {
        List<Matiere> resultat = systemeId == null
                ? matieres.findAllByOrderByNomAsc()
                : matieres.findBySystemeIdOrderByNomAsc(systemeId);
        return resultat.stream().map(MatiereResponse::depuis).toList();
    }

    @Override
    @Transactional
    public MatiereResponse creer(MatiereRequest demande) {
        SystemeEducatif systeme = systemes.findById(demande.systemeId())
                .orElseThrow(() -> new RessourceIntrouvableException("Ce système éducatif n'existe pas."));
        if (matieres.existsBySystemeIdAndCode(systeme.getId(), demande.code())) {
            throw new RegleMetierException("Une matière utilise déjà ce code dans ce système éducatif.");
        }
        return MatiereResponse.depuis(matieres.save(new Matiere(demande.nom(), demande.code(), systeme)));
    }
}
