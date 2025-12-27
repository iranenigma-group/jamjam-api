package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.GenreCreateDto;
import ir.jjiitv.jamjam.entities.Genre;
import ir.jjiitv.jamjam.services.GenreService;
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
@RequestMapping("/admin/genres")
public class GenreAdminController {
    @Autowired
    private GenreService genreService;

    // GET: Retrieve a paginated list of Genres sorted by descending createdAt,
// with an optional search parameter (searching by name)
    @GetMapping
    public ResponseEntity<Page<Genre>> getAllGenres(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Genre> genres = genreService.getAllGenres(pageable, search);
        return ResponseEntity.ok(genres);
    }

    // GET: Retrieve a single Genre by id
    @GetMapping("/{id}")
    public ResponseEntity<Genre> getGenreById(@PathVariable Long id) {
        return genreService.getGenreById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new Genre using a request DTO
    @PostMapping
    public ResponseEntity<Genre> createGenre(@RequestBody @Valid GenreCreateDto createDto) {
        Genre genre = new Genre();
        BeanUtils.copyProperties(createDto, genre);
        Genre createdGenre = genreService.createGenre(genre);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdGenre);
    }

    // PUT: Update an existing Genre using a request DTO
    @PutMapping("/{id}")
    public ResponseEntity<Genre> updateGenre(@PathVariable Long id, @RequestBody @Valid GenreCreateDto updateDto) {
        Genre existingGenre = genreService.getGenreById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Genre not found with id " + id));
        BeanUtils.copyProperties(updateDto, existingGenre);
        Genre updatedGenre = genreService.updateGenre(id, existingGenre);
        return ResponseEntity.ok(updatedGenre);
    }

    // DELETE: Delete a Genre by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGenre(@PathVariable Long id) {
        genreService.deleteGenre(id);
        return ResponseEntity.noContent().build();
    }

}
