package cm.savoirplus.taxonomie.service.impl;

import cm.savoirplus.commun.erreur.RessourceIntrouvableException;
import cm.savoirplus.taxonomie.dto.ClasseResponse;
import cm.savoirplus.taxonomie.entity.Classe;
import cm.savoirplus.taxonomie.repository.ClasseRepository;
import cm.savoirplus.taxonomie.service.ClasseService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClasseServiceImpl implements ClasseService {
    private final ClasseRepository classes;

    public ClasseServiceImpl(ClasseRepository classes) {
        this.classes = classes;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClasseResponse> lister() {
        return classes.listerAvecSysteme().stream().map(ClasseResponse::depuis).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Classe trouver(Long id){
        return classes.findById(id)
                    .orElseThrow(() -> new RessourceIntrouvableException("Cette classe n'existe pas."));
    }
}
