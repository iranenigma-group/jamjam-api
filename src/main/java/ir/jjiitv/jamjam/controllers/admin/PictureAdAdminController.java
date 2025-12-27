package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.PictureAdCreateDto;
import ir.jjiitv.jamjam.entities.PictureAd;
import ir.jjiitv.jamjam.entities.Object;
import ir.jjiitv.jamjam.services.PictureAdService;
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
@RequestMapping("/admin/pictureads")
public class PictureAdAdminController {
    @Autowired
    private PictureAdService pictureAdService;

    @Autowired
    private ObjectService objectService; // Service used to load the related Object entity

    // GET: Retrieve paginated list of PictureAds sorted by descending createdAt with optional search by title
    @GetMapping
    public ResponseEntity<Page<PictureAd>> getAllPictureAds(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<PictureAd> pictureAds = pictureAdService.getAllPictureAds(pageable, search);
        return ResponseEntity.ok(pictureAds);
    }

    // GET: Retrieve a single PictureAd by id
    @GetMapping("/{id}")
    public ResponseEntity<PictureAd> getPictureAdById(@PathVariable Long id) {
        return pictureAdService.getPictureAdById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new PictureAd using PictureAdCreateDto (request DTO only)
    @PostMapping
    public ResponseEntity<PictureAd> createPictureAd(@RequestBody @Valid PictureAdCreateDto createDto) {
        PictureAd pictureAd = new PictureAd();
        BeanUtils.copyProperties(createDto, pictureAd);
        // Load the related Object entity based on objectId from the DTO
        Object relatedObject = objectService.getObjectById(createDto.getObjectId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Object not found with id " + createDto.getObjectId()));
        pictureAd.setObject(relatedObject);
        PictureAd createdPictureAd = pictureAdService.createPictureAd(pictureAd);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPictureAd);
    }

    // PUT: Update an existing PictureAd using PictureAdUpdateDto (request DTO only)
    @PutMapping("/{id}")
    public ResponseEntity<PictureAd> updatePictureAd(@PathVariable Long id, @RequestBody @Valid PictureAdCreateDto updateDto) {
        PictureAd existingPictureAd = pictureAdService.getPictureAdById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "PictureAd not found with id " + id));
        BeanUtils.copyProperties(updateDto, existingPictureAd);
        // Update the related Object entity
        Object relatedObject = objectService.getObjectById(updateDto.getObjectId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Object not found with id " + updateDto.getObjectId()));
        existingPictureAd.setObject(relatedObject);
        PictureAd updatedPictureAd = pictureAdService.updatePictureAd(id, existingPictureAd);
        return ResponseEntity.ok(updatedPictureAd);
    }

    // DELETE: Delete a PictureAd by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePictureAd(@PathVariable Long id) {
        pictureAdService.deletePictureAd(id);
        return ResponseEntity.noContent().build();
    }

}

