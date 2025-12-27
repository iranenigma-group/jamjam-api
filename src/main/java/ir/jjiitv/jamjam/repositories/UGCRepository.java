package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.UGC;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Pageable;

@Repository
public interface UGCRepository extends JpaRepository<UGC, Long> {
    // Derived query to search in UGC title, Video title, and User's username, firstName, and lastName
        Page<UGC> findByTitleContainingIgnoreCaseOrVideo_TitleContainingIgnoreCaseOrUser_UsernameContainingIgnoreCaseOrUser_FirstNameContainingIgnoreCaseOrUser_LastNameContainingIgnoreCase(String ugcTitle, String videoTitle, String userUsername, String userFirstName, String userLastName, Pageable pageable);

}
