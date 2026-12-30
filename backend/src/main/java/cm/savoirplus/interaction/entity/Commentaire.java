package cm.savoirplus.interaction.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

/**
 * Un commentaire de lecon, ou la reponse a un commentaire.
 *
 * PROVISOIRE : l'auteur et la lecon sont de simples id, tant que les entites Utilisateur et Lecon
 * ne sont pas sur main.
 */
@Entity
public class Commentaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String contenu;

    private LocalDateTime dateCreation;

    @Enumerated(EnumType.STRING)
    private StatutCommentaire statut;

    private Long auteurId;

    private Long leconId;

    /** Le commentaire auquel celui-ci repond, ou null. */
    private Long parentId;

    protected Commentaire() {
        // requis par JPA
    }

    public Commentaire(String contenu, Long auteurId, Long leconId, Long parentId) {
        this.contenu = contenu;
        this.auteurId = auteurId;
        this.leconId = leconId;
        this.parentId = parentId;
        this.dateCreation = LocalDateTime.now();
        this.statut = StatutCommentaire.VISIBLE;
    }

    public Long getId() {
        return id;
    }

    public String getContenu() {
        return contenu;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public StatutCommentaire getStatut() {
        return statut;
    }

    public Long getAuteurId() {
        return auteurId;
    }

    public Long getLeconId() {
        return leconId;
    }

    public Long getParentId() {
        return parentId;
    }
}
