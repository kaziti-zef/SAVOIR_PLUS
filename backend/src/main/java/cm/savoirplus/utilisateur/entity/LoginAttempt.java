package cm.savoirplus.utilisateur.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/** Les echecs de connexion de suite sur un e-mail, que le compte existe ou non. */
@Entity
@Table(name = "tentative_connexion")
public class LoginAttempt {

    @Id
    private String email;

    @Column(name = "nb_echecs")
    private Integer failureCount;

    @Column(name = "dernier_echec")
    private LocalDateTime lastFailureAt;

    /** Null si l'e-mail n'est pas bloque. */
    @Column(name = "fin_blocage")
    private LocalDateTime blockedUntil;

    protected LoginAttempt() {
        // requis par JPA
    }

    public LoginAttempt(String email, Integer failureCount, LocalDateTime lastFailureAt, LocalDateTime blockedUntil) {
        this.email = email;
        this.failureCount = failureCount;
        this.lastFailureAt = lastFailureAt;
        this.blockedUntil = blockedUntil;
    }

    public String getEmail() {
        return email;
    }

    public Integer getFailureCount() {
        return failureCount;
    }

    public LocalDateTime getLastFailureAt() {
        return lastFailureAt;
    }

    public LocalDateTime getBlockedUntil() {
        return blockedUntil;
    }

    public boolean isBlockedAt(LocalDateTime moment) {
        return blockedUntil != null && moment.isBefore(blockedUntil);
    }
}
