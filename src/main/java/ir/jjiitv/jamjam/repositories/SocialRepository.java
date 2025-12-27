package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.Social;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SocialRepository extends JpaRepository<Social, Long> {
    Page<Social> findByNameContainingIgnoreCaseOrLinkContainingIgnoreCase(String name, String link, Pageable pageable);

}
