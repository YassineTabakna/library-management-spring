package ma.yassine.library_management_Spring.repositories;

import ma.yassine.library_management_Spring.entities.Auteur;
import ma.yassine.library_management_Spring.entities.Livre;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class AuteurRepositoryTest {
    @Autowired
    private AuteurRepository auteurRepository;
    @Autowired
    private LivreRepository livreRepository;

    @Test
    @DisplayName("Should save an Auteur")
    void shouldSaveAuteur(){

        Auteur auteur = new Auteur();
        auteur.setNom("Hugo");
        auteur.setPrenom("Vector");

        Auteur savedAuteur = auteurRepository.save(auteur);

        assertNotNull(savedAuteur);
        assertNotNull(savedAuteur.getId());
        assertEquals("Vector" , savedAuteur.getPrenom());
    }

    @Test
    @DisplayName("Should find Auteur by ID")
    void shouldFindAuteurById(){

        Auteur auteur = new Auteur();
        auteur.setNom("Hugo");
        auteur.setPrenom("Vector");

        Auteur savedAuteur = auteurRepository.save(auteur);

        Optional<Auteur> result = auteurRepository.findById(savedAuteur.getId());

        assertTrue(result.isPresent());
        assertEquals("Hugo" , result.get().getNom());

    }

    @Test
    @DisplayName("Should delete auteur")
    void shouldDeleteAuteur(){

        Auteur auteur = new Auteur();
        auteur.setNom("Hugo");
        auteur.setPrenom("Vector");

        Auteur savedAuteur = auteurRepository.save(auteur);

        auteurRepository.deleteById(savedAuteur.getId());

        Optional<Auteur> result = auteurRepository.findById(savedAuteur.getId());

        assertFalse(result.isPresent());

    }
    @Test
    @DisplayName("Should find all auteurs")
    void shouldFindAllAuteurs(){

        Auteur auteur1 = new Auteur();
        auteur1.setNom("Hugo");
        auteur1.setPrenom("Vector");

        Auteur auteur2 = new Auteur();
        auteur2.setNom("Kurosawa");
        auteur2.setPrenom("Akira ");

        auteurRepository.save(auteur1);
        auteurRepository.save(auteur2);

        var admins = auteurRepository.findAll();

        assertEquals(2,admins.size());
    }
    @Test
    @DisplayName("Sould associate auteur with livre")
    void shouldAssociateAuteurWithLivre(){

        Livre livre1 = new Livre();
        Livre livre2 = new Livre();

        List<Livre> livreList = new ArrayList<>();

        Livre savedLivre1 = livreRepository.save(livre1);
        Livre savedLivre2 = livreRepository.save(livre2);

        livreList.add(savedLivre1);
        livreList.add(savedLivre2);

        Auteur auteur = new Auteur();
        auteur.setLivres(livreList);


        auteur = auteurRepository.save(auteur);

        Auteur savedAuteur =
                auteurRepository.findById(auteur.getId())
                        .orElseThrow();


        assertEquals(
                2,
                savedAuteur.getLivres().size()
        );

        assertTrue(
                savedAuteur.getLivres()
                        .stream()
                        .anyMatch(c ->
                                c.getId().equals(savedLivre1.getId()))
        );

        assertTrue(
                savedAuteur.getLivres()
                        .stream()
                        .anyMatch(c ->
                                c.getId().equals(savedLivre2.getId()))
        );
    }
}
