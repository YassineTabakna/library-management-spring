package ma.yassine.library_management_Spring.repositories;

import ma.yassine.library_management_Spring.entities.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin,Long> {
}
