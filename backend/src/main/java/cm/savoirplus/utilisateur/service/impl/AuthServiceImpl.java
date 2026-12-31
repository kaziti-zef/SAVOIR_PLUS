package cm.savoirplus.utilisateur.service.impl;

import cm.savoirplus.commun.erreur.RegleMetierException;
import cm.savoirplus.taxonomie.entity.Classe;
import cm.savoirplus.taxonomie.service.ClasseService;
import cm.savoirplus.utilisateur.dto.EleveResponse;
import cm.savoirplus.utilisateur.dto.InscriptionRequest;
import cm.savoirplus.utilisateur.entity.Eleve;
import cm.savoirplus.utilisateur.repository.UtilisateurRepository;
import cm.savoirplus.utilisateur.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthServiceImpl implements AuthService {

    private final UtilisateurRepository utilisateurRepository;
    private final ClasseService classeService;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UtilisateurRepository utilisateurRepository,
                           ClasseService classeService,
                           PasswordEncoder passwordEncoder) {
        this.utilisateurRepository = utilisateurRepository;
        this.classeService = classeService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public EleveResponse inscrire(InscriptionRequest demande) {
        // Lance RessourceIntrouvableException (404) si la classe n'existe pas.
        Classe classe = classeService.trouver(demande.classId());

        if (utilisateurRepository.existsByEmailIgnoreCase(demande.email())) {
            throw new RegleMetierException("Un compte existe déjà avec cet e-mail.");
        }

        String hache = passwordEncoder.encode(demande.password());
        Eleve eleve = new Eleve(demande.lastName(), demande.firstName(), demande.email(),
                hache, demande.phone(), classe);

        return EleveResponse.depuis(utilisateurRepository.save(eleve));
    }
}