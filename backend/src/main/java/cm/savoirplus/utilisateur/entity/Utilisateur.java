package cm.savoirplus.utilisateur.entity;

import jakarta.persistence.Column;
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

    @Column(name = "nom")
    private String lastName;
    @Column(name = "prenom")
    private String firstName;
    private String email;
    @Column(name = "mot_de_passe_hache")
    private String passwordHash;
    @Column(name = "telephone")
    private String phone;
    @Column(name = "date_inscription")
    private LocalDateTime registrationDate;
    @Column(name = "actif")
    private boolean active;
    
    protected Utilisateur(){
    }

    protected Utilisateur(String lastName, String firstName, String email, String passwordHash, String phone){
        this.lastName = lastName;
        this.firstName = firstName;
        this.email = email;
        this.passwordHash = passwordHash;
        this.phone = phone;
        registrationDate = LocalDateTime.now();
        active = true;
    }
    public Long getId() {
        return id;
    }
    public String getLastName() {
        return lastName;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getEmail() {
        return email;
    }
    public String getPasswordHash() {
        return passwordHash;
    }
    public String getPhone() {
        return phone;
    }
    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }
    public boolean isActive() {
        return active;
    }

}
