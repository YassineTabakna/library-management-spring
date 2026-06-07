package ma.yassine.library_management_Spring.repositories;

import ma.yassine.library_management_Spring.entities.Membre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembreRepository extends JpaRepository<Membre,Long> {
}
