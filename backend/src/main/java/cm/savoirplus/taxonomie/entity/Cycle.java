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
public class Cycle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "nom")
    private String name;
    @Column(name = "ordre")
    private Integer displayOrder;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "type_enseignement_id")
    private TypeEnseignement educationType;

    protected Cycle(){
    }

    public Cycle(Long i, String n, Integer o, TypeEnseignement t){
        id = i;
        name = n;
        displayOrder = o;
        educationType = t;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getDisplayOrder(){return displayOrder;}

    public TypeEnseignement getEducationType() {
        return educationType;
    }
}
