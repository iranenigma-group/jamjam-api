package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.CommentCreateDto;
import ir.jjiitv.jamjam.entities.Comment;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.entities.Video;
import ir.jjiitv.jamjam.services.CommentService;
import ir.jjiitv.jamjam.services.UserService;
import ir.jjiitv.jamjam.services.VideoService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


@RestController
@RequestMapping("/admin/comments")
public class CommentAdminController {
    @Autowired
    private CommentService commentService;

    @Autowired
    private UserService userService;

    @Autowired
    private VideoService videoService;

    // GET: Retrieve paginated list of Comments sorted by descending createdAt with optional search parameter.
    @GetMapping
    public ResponseEntity<Page<Comment>> getAllComments(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Comment> comments = commentService.getAllComments(pageable, search);
        return ResponseEntity.ok(comments);
    }

    // GET: Retrieve a single Comment by id.
    @GetMapping("/{id}")
    public ResponseEntity<Comment> getCommentById(@PathVariable Long id) {
        return commentService.getCommentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new Comment using CommentCreateDto (request DTO only)
    @PostMapping
    public ResponseEntity<Comment> createComment(@RequestBody @Valid CommentCreateDto createDto) {
        Comment comment = new Comment();
        BeanUtils.copyProperties(createDto, comment);
        // Load the related User entity based on userId from DTO
        User user = userService.getUserById(createDto.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "User not found with id " + createDto.getUserId()));
        comment.setUser(user);
        // Load the related Video entity based on videoId from DTO
        Video video = videoService.getVideoById(createDto.getVideoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Video not found with id " + createDto.getVideoId()));
        comment.setVideo(video);
        Comment createdComment = commentService.createComment(comment);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdComment);
    }

    // PUT: Update an existing Comment using CommentUpdateDto (request DTO only)
    @PutMapping("/{id}")
    public ResponseEntity<Comment> updateComment(@PathVariable Long id,
                                                 @RequestBody @Valid CommentCreateDto updateDto) {
        Comment existingComment = commentService.getCommentById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Comment not found with id " + id));
        BeanUtils.copyProperties(updateDto, existingComment);
        // Update related User entity.
        User user = userService.getUserById(updateDto.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "User not found with id " + updateDto.getUserId()));
        existingComment.setUser(user);
        // Update related Video entity.
        Video video = videoService.getVideoById(updateDto.getVideoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Video not found with id " + updateDto.getVideoId()));
        existingComment.setVideo(video);
        Comment updatedComment = commentService.updateComment(id, existingComment);
        return ResponseEntity.ok(updatedComment);
    }

    // DELETE: Delete a Comment by id.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id) {
        commentService.deleteComment(id);
        return ResponseEntity.noContent().build();
    }

}
