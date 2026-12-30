package cm.savoirplus.utilisateur.service;

import cm.savoirplus.utilisateur.dto.EleveResponse;
import cm.savoirplus.utilisateur.dto.InscriptionRequest;

/** Ce qui touche a l'acces au compte. */
public interface AuthService {

    EleveResponse inscrire(InscriptionRequest demande);
}