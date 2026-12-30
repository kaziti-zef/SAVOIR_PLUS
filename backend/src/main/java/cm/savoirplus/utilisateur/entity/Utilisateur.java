package cm.savoirplus.utilisateur.entity;

import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import java.time.LocalDateTime;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "role")
public abstract class Utilisateur  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String email;
    private String motDePasseHache;
    private String telephone;
    private LocalDateTime dateInscription;
    private boolean actif;
    
    protected Utilisateur(){
    }

    protected Utilisateur(String n, String p, String e, String m, String t){
        nom = n;
        prenom = p;
        email = e;
        motDePasseHache = m;
        telephone = t;
        dateInscription = LocalDateTime.now();
        actif = true;
    }
    public Long getId() {
        return id;
    }
    public String getNom() {
        return nom;
    }
    public String getPrenom() {
        return prenom;
    }
    public String getEmail() {
        return email;
    }
    public String getMotDePasseHache() {
        return motDePasseHache;
    }
    public String getTelephone() {
        return telephone;
    }
    public LocalDateTime getDateInscription() {
        return dateInscription;
    }
    public boolean isActif() {
        return actif;
    }

}
