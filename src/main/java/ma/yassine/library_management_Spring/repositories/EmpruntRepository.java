package ma.yassine.library_management_Spring.repositories;

import ma.yassine.library_management_Spring.entities.Emprunt;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpruntRepository extends JpaRepository<Emprunt,Long> {
}
