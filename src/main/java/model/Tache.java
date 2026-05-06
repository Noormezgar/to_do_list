package model;

import jakarta.persistence.*;

@Entity
public class Tache {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;

    private boolean terminee;

    // Relation ManyToOne : une tâche appartient à un utilisateur
    @ManyToOne
    private Utilisateur utilisateur;

    public Tache() {}

    public Tache(String description, boolean terminee, Utilisateur utilisateur) {
        this.description = description;
        this.terminee = terminee;
        this.utilisateur = utilisateur;
    }

    public Long getId() { return id; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public boolean isTerminee() { return terminee; }
    public void setTerminee(boolean terminee) { this.terminee = terminee; }
    public Utilisateur getUtilisateur() { return utilisateur; }
    public void setUtilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; }
}
