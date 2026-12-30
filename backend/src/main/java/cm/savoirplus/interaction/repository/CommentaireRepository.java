package cm.savoirplus.interaction.repository;

import cm.savoirplus.interaction.entity.Commentaire;
import cm.savoirplus.interaction.entity.StatutCommentaire;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * PROVISOIRE : les requetes natives lisent les tables utilisateur et lecon. A remplacer par des appels
 * aux services de ces modules quand ils existeront.
 */
public interface CommentaireRepository extends JpaRepository<Commentaire, Long> {

    Optional<Commentaire> findByIdAndLeconIdAndStatut(Long id, Long leconId, StatutCommentaire statut);

    @Query(nativeQuery = true, value = "SELECT id FROM utilisateur WHERE lower(email) = lower(:email)")
    Optional<Long> trouverIdUtilisateur(String email);

    /** Un eleve ne voit que les lecons publiees de sa classe. Les autres roles voient toutes les lecons. */
    @Query(nativeQuery = true, value = """
            SELECT EXISTS (
                SELECT 1
                FROM lecon l
                JOIN chapitre c ON c.id = l.chapitre_id
                JOIN programme p ON p.id = c.programme_id
                JOIN utilisateur u ON u.id = :utilisateurId
                WHERE l.id = :leconId
                  AND (u.role <> 'ELEVE' OR (l.statut = 'PUBLIEE' AND p.classe_id = u.classe_id)))
            """)
    boolean leconAccessible(Long leconId, Long utilisateurId);

    /** Les commentaires visibles d'une lecon et leurs reponses, du plus ancien au plus recent. */
    @Query(nativeQuery = true, value = """
            SELECT c.id AS "id", c.contenu AS "contenu", c.date_creation AS "dateCreation",
                   c.auteur_id AS "auteurId", u.prenom || ' ' || u.nom AS "auteur", c.parent_id AS "parentId"
            FROM commentaire c
            JOIN utilisateur u ON u.id = c.auteur_id
            WHERE c.lecon_id = :leconId
              AND c.statut = 'VISIBLE'
            ORDER BY c.date_creation, c.id
            """)
    List<CommentaireAvecAuteur> listerVisibles(Long leconId);
}
