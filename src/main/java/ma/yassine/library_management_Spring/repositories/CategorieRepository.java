package ma.yassine.library_management_Spring.repositories;

import ma.yassine.library_management_Spring.entities.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategorieRepository extends JpaRepository<Categorie,Long> {
}
