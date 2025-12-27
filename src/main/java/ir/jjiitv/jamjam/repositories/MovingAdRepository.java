package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.MovingAd;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MovingAdRepository extends JpaRepository<MovingAd, Long> {
    // findAll() is inherited from JpaRepository

    Optional<MovingAd> findFirstByObject_Id(Long objectId);
    Page<MovingAd> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}
