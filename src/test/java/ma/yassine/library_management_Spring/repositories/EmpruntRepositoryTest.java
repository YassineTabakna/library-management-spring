package ma.yassine.library_management_Spring.repositories;

import ma.yassine.library_management_Spring.entities.Auteur;
import ma.yassine.library_management_Spring.entities.Emprunt;
import ma.yassine.library_management_Spring.entities.Livre;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
public class EmpruntRepositoryTest {

    @Autowired
    private EmpruntRepository empruntRepository;
    @Autowired
    private LivreRepository livreRepository;

    @Test
    @DisplayName("Should save an Emprunt")
    void shouldSaveEmprunt(){

        Emprunt emprunt = new Emprunt();
        emprunt.setDateDebut( LocalDate.now());
        emprunt.setDateFin(LocalDate.of(2026,12,12));


        Emprunt savedEmprunt = empruntRepository.save(emprunt);

        assertNotNull(savedEmprunt);
        assertNotNull(savedEmprunt.getId());
        assertEquals(LocalDate.now() , savedEmprunt.getDateDebut());
    }

    @Test
    @DisplayName("Should find Emprunt by ID")
    void shouldFindEmpruntById(){

        Emprunt emprunt = new Emprunt();
        emprunt.setDateDebut( LocalDate.now());
        emprunt.setDateFin(LocalDate.of(2026,12,12));


        Emprunt savedEmprunt = empruntRepository.save(emprunt);

        Optional<Emprunt> result = empruntRepository.findById(savedEmprunt.getId());

        assertTrue(result.isPresent());
        assertEquals(LocalDate.of(2026,12,12) , result.get().getDateFin());

    }

    @Test
    @DisplayName("Should delete emprunt")
    void shouldDeleteEmprunt(){

        Emprunt emprunt = new Emprunt();
        emprunt.setDateDebut( LocalDate.now());
        emprunt.setDateFin(LocalDate.of(2026,12,12));

        Emprunt savedEmprunt = empruntRepository.save(emprunt);

        empruntRepository.deleteById(savedEmprunt.getId());

        Optional<Emprunt> result = empruntRepository.findById(savedEmprunt.getId());

        assertFalse(result.isPresent());

    }

    @Test
    @DisplayName("Should find all emprunts")
    void shouldFindAllEmprunts(){

        Emprunt emprunt1 = new Emprunt();
        Emprunt emprunt2 = new Emprunt();

        empruntRepository.save(emprunt1);
        empruntRepository.save(emprunt2);

        var emprunts = empruntRepository.findAll();

        assertEquals(2,emprunts.size());
    }

    @Test
    @DisplayName("Sould associate emprunt with livre")
    void shouldAssociateAuteurWithLivre(){

        Livre livre1 = new Livre();
        Livre livre2 = new Livre();

        List<Livre> livreList = new ArrayList<>();

        Livre savedLivre1 = livreRepository.save(livre1);
        Livre savedLivre2 = livreRepository.save(livre2);

        livreList.add(savedLivre1);
        livreList.add(savedLivre2);

        Emprunt emprunt = new Emprunt();
        emprunt.setLivres(livreList);


        emprunt = empruntRepository.save(emprunt);

        Emprunt savedEmprunt =
                empruntRepository.findById(emprunt.getId())
                        .orElseThrow();


        assertEquals(
                2,
                savedEmprunt.getLivres().size()
        );

        assertTrue(
                savedEmprunt.getLivres()
                        .stream()
                        .anyMatch(c ->
                                c.getId().equals(savedLivre1.getId()))
        );

        assertTrue(
                savedEmprunt.getLivres()
                        .stream()
                        .anyMatch(c ->
                                c.getId().equals(savedLivre2.getId()))
        );
    }
}
