package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.AdCreateDto;
import ir.jjiitv.jamjam.entities.Ad;
import ir.jjiitv.jamjam.entities.Object;
import ir.jjiitv.jamjam.services.AdService;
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
@RequestMapping("/admin/ads")
public class AdAdminController {
    @Autowired
    private AdService adService;

    @Autowired
    private ObjectService objectService; // Service to load the related Object entity

    // GET: Retrieve a paginated list of Ads sorted by descending createdAt with optional search on adStart, adEnd, or Object title
    @GetMapping
    public ResponseEntity<Page<Ad>> getAllAds(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Ad> ads = adService.getAllAds(pageable, search);
        return ResponseEntity.ok(ads);
    }

    // GET: Retrieve a single Ad by id
    @GetMapping("/{id}")
    public ResponseEntity<Ad> getAdById(@PathVariable Long id) {
        return adService.getAdById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new Ad using AdCreateDto (request DTO only)
    @PostMapping
    public ResponseEntity<Ad> createAd(@RequestBody @Valid AdCreateDto createDto) {
        Ad ad = new Ad();
        BeanUtils.copyProperties(createDto, ad);
        // Load the related Object entity based on objectId from the DTO
        Object relatedObject = objectService.getObjectById(createDto.getObjectId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Object not found with id " + createDto.getObjectId()));
        ad.setObject(relatedObject);
        Ad createdAd = adService.createAd(ad);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAd);
    }

    // PUT: Update an existing Ad using AdUpdateDto (request DTO only)
    @PutMapping("/{id}")
    public ResponseEntity<Ad> updateAd(@PathVariable Long id, @RequestBody @Valid AdCreateDto updateDto) {
        Ad existingAd = adService.getAdById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ad not found with id " + id));
        BeanUtils.copyProperties(updateDto, existingAd);
        // Update the related Object entity
        Object relatedObject = objectService.getObjectById(updateDto.getObjectId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Object not found with id " + updateDto.getObjectId()));
        existingAd.setObject(relatedObject);
        Ad updatedAd = adService.updateAd(id, existingAd);
        return ResponseEntity.ok(updatedAd);
    }

    // DELETE: Delete an Ad by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAd(@PathVariable Long id) {
        adService.deleteAd(id);
        return ResponseEntity.noContent().build();
    }

}
