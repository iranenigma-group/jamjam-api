package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.CommentResponseDTO;
import ir.jjiitv.jamjam.dto.CreateCommentDTO;
import ir.jjiitv.jamjam.entities.Comment;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.services.CommentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    // GET /api/comments/{videoId}
    @GetMapping("/comments/{videoId}")
    public ResponseEntity<Page<CommentResponseDTO>> listCommentsByVideo(
            @PathVariable("videoId") Long videoId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Comment> comments = commentService.getActiveCommentsByVideoId(videoId, pageable);
        Page<CommentResponseDTO> dtos = comments.map(CommentResponseDTO::fromEntity);
        return ResponseEntity.ok(dtos);
    }
    // POST /api/comment - create a new comment for a given video
    @PostMapping("/auth/comment")
//    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> createComment(@Valid @RequestBody CreateCommentDTO createCommentDTO, Authentication authentication) {
        // Retrieve the authenticated user. (Assuming your User class is returned by your UserDetailsService.)
        Long userId = ((User) authentication.getPrincipal()).getId();

        Comment createdComment = commentService.createComment(createCommentDTO, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdComment);
    }
}
