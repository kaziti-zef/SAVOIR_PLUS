package cm.savoirplus.utilisateur.repository;

import cm.savoirplus.utilisateur.entity.LoginAttempt;
import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface LoginAttemptRepository extends JpaRepository<LoginAttempt, String> {

    /**
     * Ajoute un echec. Le compte repart a 1 si l'echec precedent date de periodStart ou d'avant.
     * Une seule requete SQL : le compte reste juste si plusieurs tentatives arrivent en meme temps.
     */
    @Modifying
    @Query(nativeQuery = true, value = """
            INSERT INTO tentative_connexion AS t (email, nb_echecs, dernier_echec)
            VALUES (:email, 1, :now)
            ON CONFLICT (email) DO UPDATE SET
                nb_echecs = CASE WHEN t.dernier_echec <= :periodStart THEN 1 ELSE t.nb_echecs + 1 END,
                dernier_echec = :now,
                fin_blocage = CASE WHEN t.dernier_echec > :periodStart AND t.nb_echecs + 1 >= :maxFailures
                                   THEN CAST(:blockedUntil AS TIMESTAMP) END
            """)
    void addFailure(String email, LocalDateTime now, LocalDateTime periodStart, int maxFailures,
                    LocalDateTime blockedUntil);

    @Modifying
    @Query("DELETE FROM LoginAttempt t WHERE t.email = :email")
    void clearFailures(String email);

    /** PROVISOIRE : a remplacer par UtilisateurRepository quand l'entite Utilisateur (SAV-27) sera sur main. */
    @Query(nativeQuery = true, value = """
            SELECT id AS "id", nom AS "lastName", prenom AS "firstName", email AS "email", role AS "role",
                   mot_de_passe_hache AS "passwordHash", actif AS "active"
            FROM utilisateur
            WHERE lower(email) = :email
            """)
    Optional<LoginAccount> findAccount(String email);
}
