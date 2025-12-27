package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.LiveIndex;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LiveIndexRepository extends JpaRepository<LiveIndex, Long> {
    Page<LiveIndex> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}
