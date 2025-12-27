package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.Ad;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdRepository extends JpaRepository<Ad, Long> {
    // Retrieves the first Ad, ordered by id ascending.
    Optional<Ad> findFirstByOrderByIdAsc();

    Optional<Ad> findFirstByObject_Id(Long objectId);

    Page<Ad> findByAdStartContainingIgnoreCaseOrAdEndContainingIgnoreCaseOrObject_TitleContainingIgnoreCase(String adStart, String adEnd, String objectTitle, Pageable pageable);
}
