package ma.yassine.library_management_Spring.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Membre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private String adresse;
    private String email;
    private String telephone;
    private LocalDate debutMembership;

    @OneToMany( mappedBy="membre" ,
                cascade={CascadeType.MERGE , CascadeType.PERSIST} ,
                fetch= FetchType.LAZY)
    private List<Emprunt> emprunts = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "id_plan")
    private PlanMembership planMembership;
}
