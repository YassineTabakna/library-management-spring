package ma.yassine.library_management_Spring.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlanMembership {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private int dureeJours;
    private double prix;
    private String description;

    @OneToMany( mappedBy="planMembership" ,
                cascade={CascadeType.MERGE , CascadeType.PERSIST} ,
                fetch= FetchType.LAZY)
    private List<Membre> membres = new ArrayList<>();
}
