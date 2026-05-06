package model;


// Importer les annotations JPA
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// Indiquer que cette classe est une entité JPA (table en base)
@Entity
public class Departement {

    // Clé primaire auto-générée
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nom du département
    private String nom;

    // Constructeur vide obligatoire pour JPA
    public Departement() {}

    // Constructeur avec nom
    public Departement(String nom) {
        this.nom = nom;
    }

    // Getter id (lecture)
    public Long getId() {
        return id;
    }

    // Getter nom (lecture)
    public String getNom() {
        return nom;
    }

    // Setter nom (modification)
    public void setNom(String nom) {
        this.nom = nom;
    }
}
