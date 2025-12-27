package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.SocialCreateDTO;
import ir.jjiitv.jamjam.entities.Social;
import ir.jjiitv.jamjam.services.SocialService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/social")
public class SocialAdminController {
    @Autowired
    private  SocialService socialService;

    // Create a new Social entity
    @PostMapping
    public ResponseEntity<Social> createSocial(@Valid @RequestBody SocialCreateDTO dto) {
        Social createdSocial = socialService.createSocial(dto);
        return ResponseEntity.status(201).body(createdSocial);
    }

    // Get a single Social entity by ID
    @GetMapping("/{id}")
    public ResponseEntity<Social> getSocial(@PathVariable Long id) {
        Social social = socialService.getSocialById(id);
        return ResponseEntity.ok(social);
    }

    // Get all Social entities with pagination
    @GetMapping
    public ResponseEntity<Page<Social>> getAllSocials(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Social> socials = socialService.getAllSocials(pageable, search);
        return ResponseEntity.ok(socials);
    }


    // Update a Social entity by ID
    @PutMapping("/{id}")
    public ResponseEntity<Social> updateSocial(@PathVariable Long id,
                                               @Valid @RequestBody SocialCreateDTO dto) {
        Social updatedSocial = socialService.updateSocial(id, dto);
        return ResponseEntity.ok(updatedSocial);
    }

    // Delete a Social entity by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSocial(@PathVariable Long id) {
        socialService.deleteSocial(id);
        return ResponseEntity.noContent().build();
    }
}
