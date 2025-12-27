package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.GenreDTO;
import ir.jjiitv.jamjam.entities.Genre;
import ir.jjiitv.jamjam.services.GenreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping("/categories")
    public ResponseEntity<List<GenreDTO>> getCategories() {
        List<Genre> genres = genreService.getAllGenres();
        List<GenreDTO> dtos = genres.stream()
                .map(GenreDTO::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
}
