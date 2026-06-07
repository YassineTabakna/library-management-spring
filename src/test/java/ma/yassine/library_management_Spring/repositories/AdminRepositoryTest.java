package ma.yassine.library_management_Spring.repositories;

import ma.yassine.library_management_Spring.entities.Admin;
import ma.yassine.library_management_Spring.entities.Emprunt;
import ma.yassine.library_management_Spring.repositories.AdminRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class AdminRepositoryTest {

    @Autowired
    private AdminRepository adminRepository;
    @Autowired
    private EmpruntRepository empruntRepository;

    @Test
    @DisplayName("Should save an admin")
    void shouldSaveAdmin() {

        // Arrange
        Admin admin = new Admin();
        admin.setNom("Yassine");
        admin.setPrenom("TBK");
        admin.setEmail("yassine@gmail.com");
        admin.setPassword("123456");

        // Act
        Admin savedAdmin = adminRepository.save(admin);

        // Assert
        assertNotNull(savedAdmin);
        assertNotNull(savedAdmin.getId());
        assertEquals("Yassine", savedAdmin.getNom());
    }

    @Test
    @DisplayName("Should find admin by id")
    void shouldFindAdminById() {

        // Arrange
        Admin admin = new Admin();
        admin.setNom("Yassine");
        admin.setPrenom("TBK");
        admin.setEmail("yassine@gmail.com");
        admin.setPassword("123456");

        Admin savedAdmin = adminRepository.save(admin);

        // Act
        Optional<Admin> result =
                adminRepository.findById(savedAdmin.getId());

        // Assert
        assertTrue(result.isPresent());
        assertEquals("Yassine", result.get().getNom());
    }

    @Test
    @DisplayName("Should delete admin")
    void shouldDeleteAdmin() {

        // Arrange
        Admin admin = new Admin();
        admin.setNom("Yassine");
        admin.setPrenom("TBK");
        admin.setEmail("yassine@gmail.com");
        admin.setPassword("123456");

        Admin savedAdmin = adminRepository.save(admin);

        // Act
        adminRepository.deleteById(savedAdmin.getId());

        // Assert
        Optional<Admin> result =
                adminRepository.findById(savedAdmin.getId());

        assertFalse(result.isPresent());
    }

    @Test
    @DisplayName("Should find all admins")
    void shouldFindAllAdmins() {

        // Arrange
        Admin admin1 = new Admin();
        admin1.setNom("Admin1");

        Admin admin2 = new Admin();
        admin2.setNom("Admin2");

        adminRepository.save(admin1);
        adminRepository.save(admin2);

        // Act
        var admins = adminRepository.findAll();

        // Assert
        assertEquals(2, admins.size());
    }

    @Test
    @DisplayName("Should associate admin with emprunt")
    void shouldAssociateAdminWithEmprunt() {

        // Arrange
        Admin admin = new Admin();
        admin.setNom("Yassine");
        admin.setPrenom("TBK");
        admin.setEmail("yassine@gmail.com");
        admin.setPassword("123");

        admin = adminRepository.save(admin);

        Emprunt emprunt = new Emprunt();

        // liaison
        emprunt.setAdmin(admin);

        emprunt = empruntRepository.save(emprunt);

        // Act
        Emprunt savedEmprunt =
                empruntRepository.findById(emprunt.getId())
                        .orElseThrow();

        // Assert
        assertNotNull(savedEmprunt.getAdmin());

        assertEquals(
                admin.getId(),
                savedEmprunt.getAdmin().getId()
        );
    }
}