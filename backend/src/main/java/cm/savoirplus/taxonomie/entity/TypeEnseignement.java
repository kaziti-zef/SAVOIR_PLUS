package cm.savoirplus.taxonomie.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class TypeEnseignement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String code;
    private String nom;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private SystemeEducatif systeme;

    protected TypeEnseignement() {
        // requis par JPA
    }

    public TypeEnseignement(Long i, String c, String n, SystemeEducatif sys){
        id = i;
        code = c;
        nom = n;
        systeme = sys;
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getNom() {
        return nom;
    }

    public SystemeEducatif getSysteme() {
        return systeme;
    }

}