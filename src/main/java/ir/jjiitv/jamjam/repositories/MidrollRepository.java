package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.Midroll;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MidrollRepository extends JpaRepository<Midroll, Long> {
    // Finds the first Midroll whose associated object's id matches the given objectId.
    Optional<Midroll> findFirstByObject_Id(Long objectId);
    Page<Midroll> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}
