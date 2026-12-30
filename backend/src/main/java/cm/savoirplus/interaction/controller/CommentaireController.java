package cm.savoirplus.interaction.controller;

import cm.savoirplus.interaction.dto.CommentaireResponse;
import cm.savoirplus.interaction.service.CommentaireService;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** L'utilisateur est celui qui est connecte, jamais une valeur envoyee par le front. */
@RestController
public class CommentaireController {

    private final CommentaireService commentaireService;

    public CommentaireController(CommentaireService commentaireService) {
        this.commentaireService = commentaireService;
    }

    @GetMapping("/api/lecons/{leconId}/commentaires")
    List<CommentaireResponse> lister(@PathVariable Long leconId, Principal utilisateur) {
        return commentaireService.lister(leconId, utilisateur.getName());
    }

    @DeleteMapping("/api/lecons/{leconId}/commentaires/{commentaireId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void supprimer(@PathVariable Long leconId, @PathVariable Long commentaireId, Principal utilisateur) {
        commentaireService.supprimer(leconId, commentaireId, utilisateur.getName());
    }
}
