package cm.savoirplus.taxonomie.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Cycle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nom;
    private Integer ordre;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private TypeEnseignement typeEnseignement;

    protected Cycle(){
    }

    public Cycle(Long i, String n, Integer o, TypeEnseignement t){
        id = i;
        nom = n;
        ordre = o;
        typeEnseignement = t;
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public Integer getOrdre(){return ordre;}

    public TypeEnseignement getTypeEnseignement() {
        return typeEnseignement;
    }
}
