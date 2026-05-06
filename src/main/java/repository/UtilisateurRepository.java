package repository;


import model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {

    // Pour retrouver un utilisateur par son username (utile pour la sécurité)
    Optional<Utilisateur> findByUsername(String username);

}
