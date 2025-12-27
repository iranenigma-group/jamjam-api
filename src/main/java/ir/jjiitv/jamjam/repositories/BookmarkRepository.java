package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.Bookmark;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.entities.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookmarkRepository extends JpaRepository<Bookmark, Long> {

    Optional<Bookmark> findByUserAndVideo(User user, Video video);

    @Query("select b from Bookmark b join fetch b.video where b.user = :user")
    List<Bookmark> findByUserWithVideo(@Param("user") User user);
}
