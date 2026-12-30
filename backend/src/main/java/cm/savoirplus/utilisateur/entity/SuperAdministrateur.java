package cm.savoirplus.utilisateur.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity
@DiscriminatorValue("SUPER_ADMIN")
public class SuperAdministrateur extends Utilisateur{
    protected SuperAdministrateur(){
        
    }
}