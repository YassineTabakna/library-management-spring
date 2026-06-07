package ma.yassine.library_management_Spring.repositories;




import ma.yassine.library_management_Spring.entities.Categorie;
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
public class CategorieRepositoryTest {
    @Autowired
    private CategorieRepository categorieRepository;
    @Autowired
    private LivreRepository livreRepository;

    @Test
    @DisplayName("Should save a Cateorie")
    void shouldSaveCategorie(){

        Categorie categorie = new Categorie();
        categorie.setNom("Historique");

        Categorie savedCategorie = categorieRepository.save(categorie);

        assertNotNull(savedCategorie);
        assertNotNull(savedCategorie.getId());
        assertEquals("Historique" , savedCategorie.getNom());

    }

    @Test
    @DisplayName("Should delete a categorie")
    void shouldDeleteCategorie(){

        Categorie categorie = new Categorie();
        categorie.setNom("Historique");

        Categorie savedCategorie = categorieRepository.save(categorie);

        categorieRepository.deleteById(savedCategorie.getId());

        Optional<Categorie> result = categorieRepository.findById(savedCategorie.getId());

        assertFalse(result.isPresent());

    }

    @Test
    @DisplayName("Should find categorie by id")
    void shouldFindCategorieById(){

        Categorie categorie = new Categorie();
        categorie.setNom("Historique");

        Categorie savedCategorie = categorieRepository.save(categorie);

        Optional<Categorie> result = categorieRepository.findById(savedCategorie.getId());

        assertTrue(result.isPresent());
        assertEquals("Historique",result.get().getNom());
    }

    @Test
    @DisplayName("Should find all categories")
    void shouldFindAllAuteurs(){

        Categorie categorie1 = new Categorie();
        categorie1.setNom("Historique");

        Categorie categorie2 = new Categorie();
        categorie2.setNom("Dramatique");

        categorieRepository.save(categorie1);
        categorieRepository.save(categorie2);

        var categories = categorieRepository.findAll();

        assertEquals(2,categories.size());
    }

    @Test
    @DisplayName("Should associate categorie with livre")
    void shouldAssociateCategorieWithLivre() {

        // Arrange
        Categorie categorie1 = new Categorie();
        Categorie categorie2 = new Categorie();

        List<Categorie> categories = new ArrayList<>();
        Categorie savedCategorie1 = categorieRepository.save(categorie1);
        Categorie savedCategorie2 = categorieRepository.save(categorie2);
        categories.add(savedCategorie1);
        categories.add(savedCategorie2);

        Livre livre = new Livre();

        // liaison
        livre.setCategories(categories);

        livre = livreRepository.save(livre);

        // Act
        Livre savedLivre =
                livreRepository.findById(livre.getId())
                        .orElseThrow();

        // Assert

        assertEquals(
          2,
          savedLivre.getCategories().size()
        );

        assertTrue(
                savedLivre.getCategories()
                        .stream()
                        .anyMatch(c ->
                                c.getId().equals(savedCategorie1.getId()))
        );

        assertTrue(
                savedLivre.getCategories()
                        .stream()
                        .anyMatch(c ->
                                c.getId().equals(savedCategorie2.getId()))
        );
    }

}
