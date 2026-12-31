package cm.savoirplus.utilisateur.entity;

import cm.savoirplus.taxonomie.entity.Classe;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
@DiscriminatorValue("ELEVE")
public class Eleve extends Utilisateur{
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "classe_id")
    private Classe schoolClass;

    protected Eleve(){
    }

    public Eleve(String lastName, String firstName, String email, String hashedPassword, String phone, Classe schoolClass){
        super(lastName, firstName, email, hashedPassword, phone);
        this.schoolClass = schoolClass;
    }

    public Classe getSchoolClass(){return this.schoolClass;}
}
