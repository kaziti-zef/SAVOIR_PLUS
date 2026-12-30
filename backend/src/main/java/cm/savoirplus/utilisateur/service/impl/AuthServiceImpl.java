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

    private final UtilisateurRepository userRepository;
    private final ClasseService classService;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UtilisateurRepository userRepository,
                           ClasseService classService,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.classService = classService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public EleveResponse register(InscriptionRequest request) {
        // Lance RessourceIntrouvableException (404) si la classe n'existe pas.
        Classe schoolClass = classService.findById(request.classId());

        if (userRepository.existsByEmailIgnoreCase(request.email())) {
            throw new RegleMetierException("An account already exists with this email.");
        }

        String passwordHash = passwordEncoder.encode(request.password());
        Eleve student = new Eleve(request.lastName(), request.firstName(), request.email(),
                passwordHash, request.phone(), schoolClass);

        return EleveResponse.from(userRepository.save(student));
    }
}