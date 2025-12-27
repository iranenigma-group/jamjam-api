package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.BookmarkDTO;
import ir.jjiitv.jamjam.entities.Bookmark;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.services.BookmarkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class BookmarkController {
    @Autowired
    private  BookmarkService bookmarkService;

    // Toggle bookmark: POST /api/bookmark
    @PostMapping("/bookmark")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> toggleBookmark(@Valid @RequestBody BookmarkDTO bookmarkDTO, Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        String message = bookmarkService.toggleBookmark(user, bookmarkDTO.getVideoId());
        return ResponseEntity.ok(Map.of("message", message));
    }

    // List bookmarks: GET /api/bookmark/list
    @GetMapping("/bookmark/list")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<Bookmark>> listBookmarks(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        List<Bookmark> bookmarks = bookmarkService.getBookmarksByUser(user);
        return ResponseEntity.ok(bookmarks);
    }
}
