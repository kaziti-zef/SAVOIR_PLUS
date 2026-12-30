package cm.savoirplus.interaction.controller;

import cm.savoirplus.interaction.dto.CommentaireRequest;
import cm.savoirplus.interaction.dto.CommentaireResponse;
import cm.savoirplus.interaction.service.CommentaireService;
import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CommentaireController {

    private final CommentaireService commentaireService;

    public CommentaireController(CommentaireService commentaireService) {
        this.commentaireService = commentaireService;
    }

    @GetMapping("/api/lecons/{leconId}/commentaires")
    List<CommentaireResponse> lister(@PathVariable Long leconId) {
        return commentaireService.lister(leconId);
    }

    /** L'auteur est l'utilisateur identifie, jamais une valeur envoyee par le front. */
    @PostMapping("/api/lecons/{leconId}/commentaires")
    @ResponseStatus(HttpStatus.CREATED)
    CommentaireResponse ajouter(@PathVariable Long leconId, @Valid @RequestBody CommentaireRequest demande,
                                Principal utilisateur) {
        return commentaireService.ajouter(leconId, demande, utilisateur.getName());
    }
}
