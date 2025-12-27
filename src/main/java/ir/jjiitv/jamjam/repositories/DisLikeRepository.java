package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.DisLike;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.entities.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DisLikeRepository extends JpaRepository<DisLike, Long> {
    Optional<DisLike> findByUserAndVideo(User user, Video video);
}
