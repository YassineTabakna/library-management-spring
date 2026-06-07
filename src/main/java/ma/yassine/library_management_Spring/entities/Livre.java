package ma.yassine.library_management_Spring.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Livre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private int nombreTotal;
    private int nombreDisponible;
    private String description;

    /*@ManyToOne(optional = true) //Indique explicitement à JPA que ça peut être null
    @JoinColumn(name = "id_emprunt", nullable = true) //Indique à Hibernate de créer la colonne SQL avec "NULL"
    private Emprunt emprunt;*/

    @OneToMany(mappedBy="livre",
            cascade={CascadeType.MERGE , CascadeType.PERSIST} ,
            fetch= FetchType.LAZY)
    private List<Exemplaire> exemplaires = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "id_auteur")
    private Auteur auteur;

    @ManyToMany(mappedBy = "livres",
                cascade={CascadeType.MERGE , CascadeType.PERSIST} ,
                fetch= FetchType.LAZY)
    private List<Categorie> categories = new ArrayList<>();
}
