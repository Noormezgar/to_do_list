package model;

import jakarta.persistence.*;
import model.Departement;

@Entity
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true)
    private String username;

    private String password;

    // Relation ManyToOne : un utilisateur appartient à un département
    @ManyToOne
    private Departement departement;

    public Utilisateur() {}

    public Utilisateur(String username, String password, Departement departement) {
        this.username = username;
        this.password = password;
        this.departement = departement;
    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Departement getDepartement() { return departement; }
    public void setDepartement(Departement departement) { this.departement = departement; }
}
