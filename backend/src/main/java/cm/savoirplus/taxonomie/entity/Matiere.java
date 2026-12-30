package cm.savoirplus.taxonomie.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Matiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private String code;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private SystemeEducatif systeme;

    protected Matiere() {
        // requis par JPA
    }

    public Matiere(String nom, String code, SystemeEducatif systeme) {
        this.nom = nom;
        this.code = code;
        this.systeme = systeme;
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getCode() {
        return code;
    }

    public SystemeEducatif getSysteme() {
        return systeme;
    }
}
