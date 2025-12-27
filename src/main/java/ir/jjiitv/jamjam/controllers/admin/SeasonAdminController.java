package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.services.SeasonService;
import ir.jjiitv.jamjam.dto.SeasonCreateDto;
import ir.jjiitv.jamjam.entities.Season;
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
@RequestMapping("/admin/seasons")
public class SeasonAdminController {
    @Autowired
    private SeasonService seasonService;

    @GetMapping
    public ResponseEntity<Page<Season>> getAllSeasons(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Season> seasons = seasonService.getAllSeasons(pageable, search);
        return ResponseEntity.ok(seasons);
    }


    // GET: Retrieve a single Season by id
    @GetMapping("/{id}")
    public ResponseEntity<Season> getSeasonById(@PathVariable Long id) {
        return seasonService.getSeasonById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new Season using SeasonCreateDto (request DTO only)
    @PostMapping
    public ResponseEntity<Season> createSeason(@RequestBody @Valid SeasonCreateDto createDto) {
        Season season = new Season();
        BeanUtils.copyProperties(createDto, season);
        Season createdSeason = seasonService.createSeason(season);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdSeason);
    }

    // PUT: Update an existing Season using SeasonUpdateDto (request DTO only)
    @PutMapping("/{id}")
    public ResponseEntity<Season> updateSeason(@PathVariable Long id, @RequestBody @Valid SeasonCreateDto updateDto) {
        Season existingSeason = seasonService.getSeasonById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Season not found with id " + id));
        BeanUtils.copyProperties(updateDto, existingSeason);
        Season updatedSeason = seasonService.updateSeason(id, existingSeason);
        return ResponseEntity.ok(updatedSeason);
    }

    // DELETE: Delete a Season by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSeason(@PathVariable Long id) {
        seasonService.deleteSeason(id);
        return ResponseEntity.noContent().build();
    }

}
