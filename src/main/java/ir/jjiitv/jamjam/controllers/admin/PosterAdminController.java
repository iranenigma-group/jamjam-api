package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.PosterCreateDto;
import ir.jjiitv.jamjam.entities.Poster;
import ir.jjiitv.jamjam.services.PosterService;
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

@RestController
@RequestMapping("/admin/posters")
public class PosterAdminController {

    @Autowired
    private PosterService posterService;

    // GET: Retrieve a paginated list of Posters sorted by descending createdAt
    // with an optional search parameter (e.g., searching by fileUrl).
    @GetMapping
    public ResponseEntity<Page<Poster>> getAllPosters(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Poster> posters = posterService.getAllPosters(pageable, search);
        return ResponseEntity.ok(posters);
    }

    // GET: Retrieve a single Poster by id.
    @GetMapping("/{id}")
    public ResponseEntity<Poster> getPosterById(@PathVariable Long id) {
        return posterService.getPosterById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new Poster.
    // (You can use a separate DTO if needed; this example uses the entity directly.)
    @PostMapping
    public ResponseEntity<Poster> createPoster(@RequestBody @Valid PosterCreateDto createDto) {
        Poster poster = new Poster();
        BeanUtils.copyProperties(createDto, poster);
        Poster createdPoster = posterService.createPoster(poster);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPoster);
    }


    // PUT: Update an existing Poster.
    @PutMapping("/{id}")
    public ResponseEntity<Poster> updatePoster(@PathVariable Long id, @RequestBody @Valid Poster posterDetails) {
        Poster updatedPoster = posterService.updatePoster(id, posterDetails);
        return ResponseEntity.ok(updatedPoster);
    }

    // DELETE: Delete a Poster by id.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePoster(@PathVariable Long id) {
        posterService.deletePoster(id);
        return ResponseEntity.noContent().build();
    }
}
