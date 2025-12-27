package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.MovingAdCreateDto;
import ir.jjiitv.jamjam.entities.MovingAd;
import ir.jjiitv.jamjam.entities.Object;
import ir.jjiitv.jamjam.services.MovingAdService;
import ir.jjiitv.jamjam.services.ObjectService;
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
@RequestMapping("/admin/movingads")
public class MovingAdAdminController {
    @Autowired
    private MovingAdService movingAdService;

    @Autowired
    private ObjectService objectService;

    // GET: Retrieve paginated list of MovingAds sorted by descending createdAt with optional search by title
    @GetMapping
    public ResponseEntity<Page<MovingAd>> getAllMovingAds(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<MovingAd> movingAds = movingAdService.getAllMovingAds(pageable, search);
        return ResponseEntity.ok(movingAds);
    }

    // GET: Retrieve a single MovingAd by id
    @GetMapping("/{id}")
    public ResponseEntity<MovingAd> getMovingAdById(@PathVariable Long id) {
        return movingAdService.getMovingAdById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new MovingAd using MovingAdCreateDto (request DTO only)
    @PostMapping
    public ResponseEntity<MovingAd> createMovingAd(@RequestBody @Valid MovingAdCreateDto createDto) {
        MovingAd movingAd = new MovingAd();
        BeanUtils.copyProperties(createDto, movingAd);
        // Load the related Object entity using the provided objectId from the DTO
        Object relatedObject = objectService.getObjectById(createDto.getObjectId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Object not found with id " + createDto.getObjectId()));
        movingAd.setObject(relatedObject);
        MovingAd createdMovingAd = movingAdService.createMovingAd(movingAd);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdMovingAd);
    }

    // PUT: Update an existing MovingAd using MovingAdUpdateDto (request DTO only)
    @PutMapping("/{id}")
    public ResponseEntity<MovingAd> updateMovingAd(@PathVariable Long id, @RequestBody @Valid MovingAdCreateDto updateDto) {
        MovingAd existingMovingAd = movingAdService.getMovingAdById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "MovingAd not found with id " + id));
        BeanUtils.copyProperties(updateDto, existingMovingAd);
        // Update the related Object entity from the DTO
        Object relatedObject = objectService.getObjectById(updateDto.getObjectId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Object not found with id " + updateDto.getObjectId()));
        existingMovingAd.setObject(relatedObject);
        MovingAd updatedMovingAd = movingAdService.updateMovingAd(id, existingMovingAd);
        return ResponseEntity.ok(updatedMovingAd);
    }

    // DELETE: Delete a MovingAd by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovingAd(@PathVariable Long id) {
        movingAdService.deleteMovingAd(id);
        return ResponseEntity.noContent().build();
    }

}
