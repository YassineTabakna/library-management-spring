package ma.yassine.library_management_Spring.repositories;

import ma.yassine.library_management_Spring.entities.Exemplaire;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExemplaireRepository extends JpaRepository<Exemplaire,Long> {
}
