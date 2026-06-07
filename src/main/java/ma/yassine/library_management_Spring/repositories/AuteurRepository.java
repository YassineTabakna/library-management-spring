package ma.yassine.library_management_Spring.repositories;


import ma.yassine.library_management_Spring.entities.Auteur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuteurRepository extends JpaRepository<Auteur,Long> {
}
