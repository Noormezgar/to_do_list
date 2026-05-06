package repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartementRepository<Departement> extends JpaRepository<Departement, Long> {
    // Pas besoin d’ajouter de méthode, JpaRepository fournit déjà tout le CRUD
}
