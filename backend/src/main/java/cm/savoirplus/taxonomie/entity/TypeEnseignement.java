package cm.savoirplus.taxonomie.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class TypeEnseignement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String code;
    @Column(name = "nom")
    private String name;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "systeme_id")
    private SystemeEducatif system;

    protected TypeEnseignement() {
        // requis par JPA
    }

    public TypeEnseignement(Long i, String c, String n, SystemeEducatif sys){
        id = i;
        code = c;
        name = n;
        system = sys;
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public SystemeEducatif getSystem() {
        return system;
    }

}