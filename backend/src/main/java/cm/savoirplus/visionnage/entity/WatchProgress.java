package cm.savoirplus.visionnage.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/** L'endroit ou un eleve s'est arrete dans la video d'une lecon. */
@Entity
@Table(name = "visionnage")
public class WatchProgress {

    @EmbeddedId
    private WatchProgressId id;

    @Column(name = "position_secondes")
    private int positionSeconds;

    @Column(name = "est_termine")
    private boolean completed;

    @Column(name = "date_dernier_acces")
    private LocalDateTime lastAccessAt;

    protected WatchProgress() {
        // requis par JPA
    }

    public WatchProgress(WatchProgressId id) {
        this.id = id;
    }

    /** Une lecon terminee le reste, meme si l'eleve la regarde a nouveau. */
    public void update(int positionSeconds, boolean completed) {
        this.positionSeconds = positionSeconds;
        this.completed = this.completed || completed;
        this.lastAccessAt = LocalDateTime.now();
    }

    public WatchProgressId getId() {
        return id;
    }

    public int getPositionSeconds() {
        return positionSeconds;
    }

    public boolean isCompleted() {
        return completed;
    }

    public LocalDateTime getLastAccessAt() {
        return lastAccessAt;
    }
}
