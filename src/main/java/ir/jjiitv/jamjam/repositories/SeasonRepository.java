package ir.jjiitv.jamjam.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import ir.jjiitv.jamjam.entities.Season;
import org.springframework.stereotype.Repository;

@Repository
public interface SeasonRepository extends JpaRepository<Season, Long> {
    Page<Season> findByNameContainingIgnoreCase(String name,  Pageable pageable);

}