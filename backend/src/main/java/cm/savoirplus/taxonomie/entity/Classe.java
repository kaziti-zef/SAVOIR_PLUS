package cm.savoirplus.taxonomie.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Classe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String code;
    private String nom;
    private Integer ordre;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Cycle cycle;

    protected Classe(){
    }

    public Classe(Long i, String c, String n, Integer o, Cycle cyc){
        id = i;
        code = c;
        nom = n;
        ordre = o;
        cycle = cyc;
    }

    public Long getId() {
        return id;
    }

    public String getCode(){return code;}

    public String getNom() {
        return nom;
    }

    public Integer getOrdre(){return ordre;}

    public Cycle getCycle() {
        return cycle;
    }
}

