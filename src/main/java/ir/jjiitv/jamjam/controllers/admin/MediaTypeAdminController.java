package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.MediaTypeCreateDto;
import ir.jjiitv.jamjam.entities.MediaType;
import ir.jjiitv.jamjam.services.MediaTypeService;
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
@RequestMapping("/admin/mediatypes")
public class MediaTypeAdminController {
    @Autowired
    private MediaTypeService mediaTypeService;

    @GetMapping
    public ResponseEntity<Page<MediaType>> getAllMediaTypes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {
        // Build the pageable sorted by createdAt descending
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<MediaType> mediaTypes = mediaTypeService.getAllMediaTypesPage(pageable, search);
        return ResponseEntity.ok(mediaTypes);
    }

    // Retrieve a single MediaType by id
    @GetMapping("/{id}")
    public ResponseEntity<MediaType> getMediaTypeById(@PathVariable Long id) {
        return mediaTypeService.getMediaTypeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MediaType> createMediaType(@RequestBody @Valid MediaTypeCreateDto createDto) {
        MediaType mediaType = new MediaType();
        BeanUtils.copyProperties(createDto, mediaType);
        MediaType createdMediaType = mediaTypeService.createMediaType(mediaType);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdMediaType);
    }

    // Update an existing MediaType
    @PutMapping("/{id}")
    public ResponseEntity<MediaType> updateMediaType(@PathVariable Long id, @RequestBody MediaType mediaTypeDetails) {
        try {
            MediaType updatedMediaType = mediaTypeService.updateMediaType(id, mediaTypeDetails);
            return ResponseEntity.ok(updatedMediaType);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete a MediaType
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMediaType(@PathVariable Long id) {
        mediaTypeService.deleteMediaType(id);
        return ResponseEntity.noContent().build();
    }

}
