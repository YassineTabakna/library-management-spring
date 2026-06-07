package ma.yassine.library_management_Spring.repositories;

import ma.yassine.library_management_Spring.entities.Emprunt;
import ma.yassine.library_management_Spring.entities.Livre;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
public class LivreRepositoryTest {

    @Autowired
    private LivreRepository livreRepository;
    @Test
    @DisplayName("Should save an livre")
    void shouldSaveLivre(){

        Livre livre = new Livre();
        livre.setNom("Antigone");
        livre.setNombreDisponible(3);
        livre.setNombreTotal(5);


        Livre savedLivre = livreRepository.save(livre);

        assertNotNull(savedLivre);
        assertNotNull(savedLivre.getId());
        assertEquals(3 , savedLivre.getNombreDisponible());
    }

    @Test
    @DisplayName("Should find Livre by ID")
    void shouldFindLivreById(){

        Livre livre = new Livre();
        livre.setNom("Antigone");
        livre.setNombreDisponible(3);
        livre.setNombreTotal(5);


        Livre savedLivre = livreRepository.save(livre);

        Optional<Livre> result = livreRepository.findById(savedLivre.getId());

        assertTrue(result.isPresent());
        assertEquals("Antigone" , result.get().getNom());

    }

    @Test
    @DisplayName("Should delete livre")
    void shouldDeleteLivre(){

        Livre livre = new Livre();
        livre.setNom("Antigone");
        livre.setNombreDisponible(3);
        livre.setNombreTotal(5);


        Livre savedLivre = livreRepository.save(livre);

        livreRepository.deleteById(savedLivre.getId());

        Optional<Livre> result = livreRepository.findById(savedLivre.getId());

        assertFalse(result.isPresent());

    }

    @Test
    @DisplayName("Should find all livres")
    void shouldFindAllLivres(){

        Livre livre1 = new Livre();
        Livre livre2 = new Livre();

        livreRepository.save(livre1);
        livreRepository.save(livre2);

        var livres = livreRepository.findAll();

        assertEquals(2,livres.size());
    }
}
