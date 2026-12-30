package cm.savoirplus.utilisateur.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("ADMIN")
public class Administrateur extends Utilisateur{
    protected Administrateur(){
        
    }
}
