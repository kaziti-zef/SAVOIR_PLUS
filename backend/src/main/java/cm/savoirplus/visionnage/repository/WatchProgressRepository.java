package cm.savoirplus.visionnage.repository;

import cm.savoirplus.visionnage.entity.WatchProgress;
import cm.savoirplus.visionnage.entity.WatchProgressId;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface WatchProgressRepository extends JpaRepository<WatchProgress, WatchProgressId> {

    /**
     * La lecon, si elle est publiee et si elle appartient a la classe de l'eleve.
     *
     * PROVISOIRE : a remplacer par un appel aux services des modules lecon et utilisateur quand ils existeront.
     */
    @Query(nativeQuery = true, value = """
            SELECT u.id AS "studentId", l.duree_secondes AS "durationSeconds"
            FROM utilisateur u
            JOIN programme p ON p.classe_id = u.classe_id
            JOIN chapitre c ON c.programme_id = p.id
            JOIN lecon l ON l.chapitre_id = c.id
            WHERE lower(u.email) = lower(:email)
              AND u.role = 'ELEVE'
              AND l.id = :lessonId
              AND l.statut = 'PUBLIEE'
            """)
    Optional<WatchedLesson> findWatchedLesson(Long lessonId, String email);
}
