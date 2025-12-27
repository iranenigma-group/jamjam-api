package ir.jjiitv.jamjam.controllers.admin;


import ir.jjiitv.jamjam.dto.ImageCreateDto;
import ir.jjiitv.jamjam.entities.Image;
import ir.jjiitv.jamjam.entities.LiveIndex;
import ir.jjiitv.jamjam.services.ImageService;
import ir.jjiitv.jamjam.services.LiveIndexService;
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
@RequestMapping("/admin/images")
public class ImageController {

    @Autowired
    private ImageService imageService;

    @Autowired
    private LiveIndexService liveIndexService;

    // GET: Retrieve a paginated list of Images sorted by descending createdAt with an optional search parameter.
    @GetMapping
    public ResponseEntity<Page<Image>> getAllImages(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false, name = "live_id") Long liveId) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Image> images = imageService.getAllImages(pageable, search, liveId);
        return ResponseEntity.ok(images);
    }

    // GET: Retrieve a single Image by id.
    @GetMapping("/{id}")
    public ResponseEntity<Image> getImageById(@PathVariable Long id) {
        return imageService.getImageById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new Image using ImageCreateDto (request DTO only).
    @PostMapping
    public ResponseEntity<Image> createImage(@RequestBody @Valid ImageCreateDto createDto) {
        Image image = new Image();
        BeanUtils.copyProperties(createDto, image);

        // Load the related LiveIndex entity using liveId from the DTO.
        LiveIndex liveIndex = liveIndexService.getLiveIndexById(createDto.getLiveId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "LiveIndex not found with id " + createDto.getLiveId()));
        image.setLive(liveIndex);

        Image createdImage = imageService.createImage(image);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdImage);
    }

    // PUT: Update an existing Image using ImageUpdateDto (request DTO only).
    @PutMapping("/{id}")
    public ResponseEntity<Image> updateImage(@PathVariable Long id, @RequestBody @Valid ImageCreateDto updateDto) {
        Image existingImage = imageService.getImageById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Image not found with id " + id));
        BeanUtils.copyProperties(updateDto, existingImage);

        // Update the related LiveIndex entity.
        LiveIndex liveIndex = liveIndexService.getLiveIndexById(updateDto.getLiveId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "LiveIndex not found with id " + updateDto.getLiveId()));
        existingImage.setLive(liveIndex);

        Image updatedImage = imageService.updateImage(id, existingImage);
        return ResponseEntity.ok(updatedImage);
    }

    // DELETE: Delete an Image by id.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteImage(@PathVariable Long id) {
        imageService.deleteImage(id);
        return ResponseEntity.noContent().build();
    }
}
