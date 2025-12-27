package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.PictureAd;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PictureAdRepository extends JpaRepository<PictureAd, Long> {
    // Finds the first PictureAd where the associated object's id matches the given objectId.
    Optional<PictureAd> findFirstByObject_Id(Long objectId);
    Page<PictureAd> findByTitleContainingIgnoreCase(String title, Pageable pageable);

}
