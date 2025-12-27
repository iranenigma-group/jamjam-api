package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.dto.CreateCommentDTO;
import ir.jjiitv.jamjam.entities.Comment;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.entities.Video;
import ir.jjiitv.jamjam.repositories.CommentRepository;
import ir.jjiitv.jamjam.repositories.VideoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final VideoRepository videoRepository;

    public CommentService(CommentRepository commentRepository, VideoRepository videoRepository) {
        this.commentRepository = commentRepository;
        this.videoRepository = videoRepository;
    }

    public Page<Comment> getActiveCommentsByVideoId(Long videoId, Pageable pageable) {
        return commentRepository.findByVideoIdAndActiveTrue(videoId, pageable);
    }


    public Comment createComment(CreateCommentDTO dto, Long userId) {
        Video video = videoRepository.findById(dto.getVideoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Video not found"));

        Comment comment = new Comment();
        comment.setBody(dto.getContent());
        comment.setVideo(video);

        // Assuming the Comment entity has a field 'user' of type User.
        User user = new User();
        user.setId(userId);
        comment.setUser(user);

        // Optionally, set comment to active if that's your business rule.
        comment.setActive(true);

        return commentRepository.save(comment);
    }

    public Page<Comment> getAllComments(Pageable pageable, String search) {
        if (search == null || search.trim().isEmpty()) {
            return commentRepository.findAll(pageable);
        } else {
            return commentRepository.findByBodyContainingIgnoreCaseOrUser_UsernameContainingIgnoreCaseOrVideo_TitleContainingIgnoreCase(
                    search, search, search, pageable);
        }
    }

    public Optional<Comment> getCommentById(Long id) {
        return commentRepository.findById(id);
    }


    public Comment createComment(Comment comment) {
        return commentRepository.save(comment);
    }

    public Comment updateComment(Long id, Comment commentDetails) {
        return commentRepository.findById(id)
                .map(comment -> {
                    comment.setBody(commentDetails.getBody());
                    comment.setActive(commentDetails.isActive());
                    comment.setUser(commentDetails.getUser());
                    comment.setVideo(commentDetails.getVideo());
                    return commentRepository.save(comment);
                }).orElseThrow(() -> new RuntimeException("Comment not found with id " + id));
    }

    public void deleteComment(Long id) {
        commentRepository.deleteById(id);
    }

}
