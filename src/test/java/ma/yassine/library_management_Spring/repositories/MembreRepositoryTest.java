package ma.yassine.library_management_Spring.repositories;

import ma.yassine.library_management_Spring.entities.Membre;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
public class MembreRepositoryTest {
    @Autowired
    private MembreRepository membreRepository;
    @Test
    @DisplayName("Should save an membre")
    void shouldSaveMembre(){

        Membre membre = new Membre();
        membre.setNom("Yassine");

        Membre savedMembre = membreRepository.save(membre);

        assertNotNull(savedMembre);
        assertNotNull(savedMembre.getId());
        assertEquals("Yassine" , savedMembre.getNom());
    }

    @Test
    @DisplayName("Should find Membre by ID")
    void shouldFindMembreById(){

        Membre membre = new Membre();
        membre.setNom("Yassine");

        Membre savedMembre = membreRepository.save(membre);

        Optional<Membre> result = membreRepository.findById(savedMembre.getId());

        assertTrue(result.isPresent());
        assertEquals("Yassine" , result.get().getNom());

    }

    @Test
    @DisplayName("Should delete membre")
    void shouldDeleteMembre(){

        Membre membre = new Membre();
        membre.setNom("Yassine");

        Membre savedMembre = membreRepository.save(membre);

        membreRepository.deleteById(savedMembre.getId());

        Optional<Membre> result = membreRepository.findById(savedMembre.getId());

        assertFalse(result.isPresent());

    }

    @Test
    @DisplayName("Should find all membres")
    void shouldFindAllMembres(){

        Membre membre1 = new Membre();
        Membre membre2 = new Membre();

        membreRepository.save(membre1);
        membreRepository.save(membre2);

        var membres = membreRepository.findAll();

        assertEquals(2,membres.size());
    }
}
