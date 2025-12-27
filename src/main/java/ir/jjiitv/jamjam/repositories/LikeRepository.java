package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.Like;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.entities.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.List;
import java.util.Optional;

@Repository
public interface LikeRepository extends JpaRepository<Like, Long> {
    Optional<Like> findByUserAndVideo(User user, Video video);

    List<Like> findByUser(User user);

    @Query("select l from Like l join fetch l.video where l.user = :user")
    List<Like> findByUserWithVideo(@Param("user") User user);
}
