package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.ObjectCreateDto;
import ir.jjiitv.jamjam.dto.ObjectUpdateDTO;
import ir.jjiitv.jamjam.entities.Object;
import ir.jjiitv.jamjam.entities.Season;
import ir.jjiitv.jamjam.entities.Video;
import ir.jjiitv.jamjam.services.ObjectService;
import ir.jjiitv.jamjam.services.SeasonService;
import ir.jjiitv.jamjam.services.VideoService;
import jakarta.validation.Valid;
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
@RequestMapping("/admin/objects")

public class ObjectAdminController {

    @Autowired
    private ObjectService objectService;

    @Autowired
    private SeasonService seasonService;

    @Autowired
    private VideoService videoService;

    // Get a paginated list of objects
    @GetMapping
    public ResponseEntity<Page<Object>> getAllObjects(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long videoId
            ) {
        // Build the pageable sorted by createdAt descending
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Object> objects = objectService.getObjects(pageable, search , videoId);
        return ResponseEntity.ok(objects);
    }


    // Get a single object by id
    @GetMapping("/{id}")
    public ResponseEntity<Object> getObjectById(@PathVariable Long id) {
        return objectService.getObjectById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Create a new object
    @PostMapping
    public ResponseEntity<Object> createObject(@RequestBody @Valid ObjectCreateDto dto) {
        // Verify that the video exists
        Video video = videoService.getVideoById(dto.getVideoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "ویدیو انتخاب شده وجود ندارد"));

        // Verify that the season exists if seasonId is provided
        Season season = null;
        if (dto.getSeasonId() != null) {
            season = seasonService.getSeasonById(dto.getSeasonId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "فصل انتخاب شده وجود ندارد"));
        }

        // Map DTO to entity
        Object obj = new Object();
        obj.setTitle(dto.getTitle());
        obj.setVideoObject(dto.getVideoObject());
        obj.setDescription(dto.getDescription());
        obj.setPoster(dto.getPoster());
        obj.setCount(dto.getCount());
        obj.setVideo(video);
        obj.setSeason(season);

        Object createdObj = objectService.createObject(obj);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdObj);
    }

    // Update an existing object
    @PutMapping("/{id}")
    public ResponseEntity<String> updateObject(@PathVariable Long id, @RequestBody ObjectUpdateDTO objectDetails) {
        Object updatedObject = objectService.updateObject(id, objectDetails);
        return ResponseEntity.ok("ok");

    }

    // Delete an object
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteObject(@PathVariable Long id) {
        objectService.deleteObject(id);
        return ResponseEntity.noContent().build();
    }
}