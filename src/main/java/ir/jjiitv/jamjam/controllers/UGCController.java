package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.UGCCreateDTO;
import ir.jjiitv.jamjam.entities.UGC;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.services.UGCService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/auth")

public class UGCController {

    private final UGCService ugcService;

    public UGCController(UGCService ugcService) {
        this.ugcService = ugcService;
    }

    // POST /api/ugc: Handles file upload and UGC creation.
    @PostMapping("/ugc")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> createUGC(
            @Valid @ModelAttribute UGCCreateDTO ugcCreateDTO,
            @RequestPart("file") MultipartFile file,
            Authentication authentication) {
        try {
            // Get the authenticated user.
            User user = (User) authentication.getPrincipal();

            // Create the UGC record.
            UGC createdUGC = ugcService.createUGC(user, ugcCreateDTO, file);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdUGC);
        } catch (Exception e) {
            // Log unexpected errors (you might use a logger in production)
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("{\"error\": \"Internal server error\"}");
        }
    }
}
