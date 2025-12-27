package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    // Find active comments by video ID.
    Page<Comment> findByVideoIdAndActiveTrue(Long videoId, Pageable pageable);
    Page<Comment> findByBodyContainingIgnoreCaseOrUser_UsernameContainingIgnoreCaseOrVideo_TitleContainingIgnoreCase( String body, String userUsername, String videoTitle, Pageable pageable );
}
