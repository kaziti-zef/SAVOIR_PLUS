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

    private final MatiereRepository subjects;
    private final SystemeEducatifRepository systems;

    public MatiereServiceImpl(MatiereRepository subjects, SystemeEducatifRepository systems) {
        this.subjects = subjects;
        this.systems = systems;
    }

    @Override
    @Transactional(readOnly = true)
    public List<MatiereResponse> list(Long systemId) {
        List<Matiere> result = systemId == null
                ? subjects.findAllByOrderByNameAsc()
                : subjects.findBySystemIdOrderByNameAsc(systemId);
        return result.stream().map(MatiereResponse::from).toList();
    }

    @Override
    @Transactional
    public MatiereResponse create(MatiereRequest request) {
        SystemeEducatif system = systems.findById(request.systemId())
                .orElseThrow(() -> new RessourceIntrouvableException("This education system does not exist."));
        if (subjects.existsBySystemIdAndCode(system.getId(), request.code())) {
            throw new RegleMetierException("A subject already uses this code in this education system.");
        }
        return MatiereResponse.from(subjects.save(new Matiere(request.name(), request.code(), system)));
    }
}
