package cm.savoirplus.interaction.repository;

import cm.savoirplus.interaction.entity.Commentaire;
import cm.savoirplus.interaction.entity.StatutCommentaire;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentaireRepository extends JpaRepository<Commentaire, Long> {

    /** Charge l'auteur dans la meme requete, au lieu d'une requete par commentaire. */
    @EntityGraph(attributePaths = "auteur")
    List<Commentaire> findByLeconIdAndStatutOrderByDateCreationAscIdAsc(Long leconId, StatutCommentaire statut);

    Optional<Commentaire> findByIdAndLeconId(Long id, Long leconId);
}
