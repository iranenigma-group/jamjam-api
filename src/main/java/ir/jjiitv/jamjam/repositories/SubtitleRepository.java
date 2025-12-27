package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.Subtitle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubtitleRepository extends JpaRepository<Subtitle, Long> {
    Page<Subtitle> findByLanguageContainingIgnoreCase(String search, Pageable pageable);
}