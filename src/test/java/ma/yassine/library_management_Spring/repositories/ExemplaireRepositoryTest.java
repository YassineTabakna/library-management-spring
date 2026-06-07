package ma.yassine.library_management_Spring.repositories;

import ma.yassine.library_management_Spring.entities.Exemplaire;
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
public class ExemplaireRepositoryTest {
    @Autowired
    private ExemplaireRepository exemplaireRepository;
    @Test
    @DisplayName("Should save an exemplaire")
    void shouldSaveExemplaire(){

        Exemplaire exemplaire = new Exemplaire();
        exemplaire.setDisponible(true);

        Exemplaire savedExemplaire = exemplaireRepository.save(exemplaire);

        assertNotNull(savedExemplaire);
        assertNotNull(savedExemplaire.getId());

        assertTrue( savedExemplaire.isDisponible());
    }

    @Test
    @DisplayName("Should find Exemplaire by ID")
    void shouldFindExemplaireById(){

        Exemplaire exemplaire = new Exemplaire();
        exemplaire.setDisponible(false);

        Exemplaire savedExemplaire = exemplaireRepository.save(exemplaire);

        Optional<Exemplaire> result = exemplaireRepository.findById(savedExemplaire.getId());

        assertTrue(result.isPresent());
        assertFalse(result.get().isDisponible());

    }

    @Test
    @DisplayName("Should delete exemplaire")
    void shouldDeleteExemplaire(){

        Exemplaire exemplaire = new Exemplaire();
        exemplaire.setDisponible(true);

        Exemplaire savedExemplaire = exemplaireRepository.save(exemplaire);

        exemplaireRepository.deleteById(savedExemplaire.getId());

        Optional<Exemplaire> result = exemplaireRepository.findById(savedExemplaire.getId());

        assertFalse(result.isPresent());

    }

    @Test
    @DisplayName("Should find all exemplaires")
    void shouldFindAllExemplaires(){

        Exemplaire exemplaire1 = new Exemplaire();
        Exemplaire exemplaire2 = new Exemplaire();

        exemplaireRepository.save(exemplaire1);
        exemplaireRepository.save(exemplaire2);

        var exemplaires = exemplaireRepository.findAll();

        assertEquals(2,exemplaires.size());
    }
}
