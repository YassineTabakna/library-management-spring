package ma.yassine.library_management_Spring.repositories;

import ma.yassine.library_management_Spring.entities.PlanMembership;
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
public class PlanMembershipRepositoryTest {
    @Autowired
    private PlanMembershipRepository planMembershipRepository;
    @Test
    @DisplayName("Should save an planMembership")
    void shouldSavePlanMembership(){

        PlanMembership planMembership = new PlanMembership();
        planMembership.setNom("Pro");

        PlanMembership savedPlanMembership = planMembershipRepository.save(planMembership);

        assertNotNull(savedPlanMembership);
        assertNotNull(savedPlanMembership.getId());
        assertEquals("Pro" , savedPlanMembership.getNom());
    }

    @Test
    @DisplayName("Should find PlanMembership by ID")
    void shouldFindPlanMembershipById(){

        PlanMembership planMembership = new PlanMembership();
        planMembership.setNom("Pro");

        PlanMembership savedPlanMembership = planMembershipRepository.save(planMembership);

        Optional<PlanMembership> result = planMembershipRepository.findById(savedPlanMembership.getId());

        assertTrue(result.isPresent());
        assertEquals("Pro" , result.get().getNom());

    }

    @Test
    @DisplayName("Should delete planMembership")
    void shouldDeletePlanMembership(){

        PlanMembership planMembership = new PlanMembership();
        planMembership.setNom("Pro");

        PlanMembership savedPlanMembership = planMembershipRepository.save(planMembership);

        planMembershipRepository.deleteById(savedPlanMembership.getId());

        Optional<PlanMembership> result = planMembershipRepository.findById(savedPlanMembership.getId());

        assertFalse(result.isPresent());

    }

    @Test
    @DisplayName("Should find all planMemberships")
    void shouldFindAllPlanMemberships(){

        PlanMembership planMembership1 = new PlanMembership();
        PlanMembership planMembership2 = new PlanMembership();

        planMembershipRepository.save(planMembership1);
        planMembershipRepository.save(planMembership2);

        var planMemberships = planMembershipRepository.findAll();

        assertEquals(2,planMemberships.size());
    }
}
