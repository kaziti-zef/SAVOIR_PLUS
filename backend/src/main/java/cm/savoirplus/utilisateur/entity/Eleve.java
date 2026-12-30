package cm.savoirplus.utilisateur.entity;

import cm.savoirplus.taxonomie.entity.Classe;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;

@Entity
@DiscriminatorValue("ELEVE")
public class Eleve extends Utilisateur{
    @ManyToOne(fetch = FetchType.LAZY)
    private Classe classe;

    protected Eleve(){
    }

    public Eleve(String nom, String prenom, String email, String motDePasseHache, String telephone, Classe classe){
        super(nom, prenom, email, motDePasseHache, telephone);
        this.classe = classe;
    }

    public Classe getClasse(){return this.classe;}
}
