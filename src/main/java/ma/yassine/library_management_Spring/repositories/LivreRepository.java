package ma.yassine.library_management_Spring.repositories;

import ma.yassine.library_management_Spring.entities.Livre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivreRepository extends JpaRepository<Livre,Long> {
}
