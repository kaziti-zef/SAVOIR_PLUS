package cm.savoirplus.visionnage.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;

/** Un eleve a une seule ligne par lecon. */
@Embeddable
public record WatchProgressId(
        @Column(name = "eleve_id") Long studentId,
        @Column(name = "lecon_id") Long lessonId) implements Serializable {
}
