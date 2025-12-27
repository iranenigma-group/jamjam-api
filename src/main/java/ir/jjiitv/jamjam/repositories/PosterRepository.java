package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.Poster;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface PosterRepository extends JpaRepository<Poster, Long> {

    // Deactivate all currently active posters.
    @Transactional
    @Modifying
    @Query("update Poster p set p.active = false where p.active = true")
    void deactivateAll();

    // Deactivate all active posters except the one with the given id.
    @Transactional
    @Modifying
    @Query("update Poster p set p.active = false where p.id <> :id and p.active = true")
    void deactivateOtherPosters(Long id);

    // For optional search: search by fileUrl (or modify to search by another field if desired).
    Page<Poster> findByFileUrlContainingIgnoreCase(String fileUrl, Pageable pageable);
    Optional<Poster> findByActiveTrue();

}
