package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.DisLikeDTO;
import ir.jjiitv.jamjam.dto.LikeDTO;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.entities.Like;
import ir.jjiitv.jamjam.services.ReactionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/auth")
public class ReactionController {

    private final ReactionService reactionService;

    public ReactionController(ReactionService reactionService) {
        this.reactionService = reactionService;
    }

    // Toggle like: POST /api/like
    @PostMapping("/like")
//    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> toggleLike(@Valid @RequestBody LikeDTO likeDTO, Authentication authentication) {
//        if (authentication == null) {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//                    .body(Map.of("message", "Not authorized."));
//        }
        User user = (User) authentication.getPrincipal();
        String message = reactionService.toggleLike(user, likeDTO.getVideoId());
        return ResponseEntity.ok(Map.of("message", message));
    }


    // Toggle dislike: POST /api/dislike
    @PostMapping("/dislike")
//    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> toggleDislike(@AuthenticationPrincipal User user, @Valid @RequestBody DisLikeDTO disLikeDTO) {
        String message = reactionService.toggleDislike(user, disLikeDTO.getVideoId());
        return ResponseEntity.ok(Map.of("message", message));
    }


    @GetMapping("/like/list")
    public ResponseEntity<List<Like>> listLikes(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        List<Like> likes = reactionService.getLikesByUser(user);
        return ResponseEntity.ok(likes);
    }
}
