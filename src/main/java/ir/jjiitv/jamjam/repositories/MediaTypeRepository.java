package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.MediaType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MediaTypeRepository extends JpaRepository<MediaType, Long> {
    Page<MediaType> findByTitleContainingIgnoreCase(String search, Pageable pageable);

    Optional<MediaType> findBySlug(String slug);
}
