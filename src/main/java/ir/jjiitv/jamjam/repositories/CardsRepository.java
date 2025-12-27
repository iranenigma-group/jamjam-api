package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.Cards;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CardsRepository extends JpaRepository<Cards, Long> {
    // findAll() is inherited from JpaRepository.
    Optional<Cards> findFirstByObject_Id(Long objectId);
    Page<Cards> findByTitleContainingIgnoreCase(String title, Pageable pageable);

}
