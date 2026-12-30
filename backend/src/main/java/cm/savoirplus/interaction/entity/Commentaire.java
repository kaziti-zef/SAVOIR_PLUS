package cm.savoirplus.interaction.entity;

import cm.savoirplus.lecon.entity.Lecon;
import cm.savoirplus.utilisateur.entity.Utilisateur;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import java.time.LocalDateTime;

@Entity
public class Commentaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String contenu;

    private LocalDateTime dateCreation;

    @Enumerated(EnumType.STRING)
    private StatutCommentaire statut;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Utilisateur auteur;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Lecon lecon;

    /** Le commentaire auquel celui-ci repond, ou null. */
    @ManyToOne(fetch = FetchType.LAZY)
    private Commentaire parent;

    protected Commentaire() {
        // requis par JPA
    }

    public Commentaire(String contenu, Utilisateur auteur, Lecon lecon, Commentaire parent) {
        this.contenu = contenu;
        this.auteur = auteur;
        this.lecon = lecon;
        this.parent = parent;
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

    public Utilisateur getAuteur() {
        return auteur;
    }

    public Lecon getLecon() {
        return lecon;
    }

    public Commentaire getParent() {
        return parent;
    }
}
