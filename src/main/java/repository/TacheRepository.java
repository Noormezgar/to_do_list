package repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TacheRepository<Tache> extends JpaRepository<Tache, Long> {

    // Pour récupérer toutes les tâches d’un utilisateur donné (par son id)
    List<Tache> findByUtilisateurId(Long utilisateurId);

}
