package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.LiveIndexCreateDto;
import ir.jjiitv.jamjam.entities.LiveIndex;
import ir.jjiitv.jamjam.entities.Video;
import ir.jjiitv.jamjam.services.LiveIndexService;
import ir.jjiitv.jamjam.services.VideoService;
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
import ir.jjiitv.jamjam.dto.LiveIndexAdminDTO;

import java.util.Map;

@RestController
@RequestMapping("/admin/liveindexes")
public class LiveIndexAdminController {
    @Autowired
    private LiveIndexService liveIndexService;

    @Autowired
    private VideoService videoService;

    // GET: Retrieve a paginated list of LiveIndexes sorted by descending createdAt with an optional search parameter (by title)
//    @GetMapping
//    public ResponseEntity<Page<LiveIndex>> getAllLiveIndexes(
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "10") int size,
//            @RequestParam(required = false) String search) {
//        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
//        Page<LiveIndex> liveIndexes = liveIndexService.getAllLiveIndexes(pageable, search);
//        return ResponseEntity.ok(liveIndexes);
//    }

    @GetMapping
    public ResponseEntity<Page<LiveIndexAdminDTO>> getAllLiveIndexes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<LiveIndexAdminDTO> result = liveIndexService.getAllLiveIndexes(pageable, search);
        return ResponseEntity.ok(result);
    }

    // GET: Retrieve a single LiveIndex by id
    @GetMapping("/{id}")
    public ResponseEntity<LiveIndexAdminDTO> getLiveIndexById(@PathVariable Long id) {
        return liveIndexService.getLiveIndexDtoById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new LiveIndex using LiveIndexCreateDto (request DTO only)
    @PostMapping
    public ResponseEntity<LiveIndex> createLiveIndex(@RequestBody @Valid LiveIndexCreateDto createDto) {
        LiveIndex liveIndex = new LiveIndex();
        BeanUtils.copyProperties(createDto, liveIndex);
        // Load the related Video entity based on videoId from the DTO and assign it to "notLive"
        Video relatedVideo = videoService.getVideoById(createDto.getVideoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Video not found with id " + createDto.getVideoId()));
        liveIndex.setNotLive(relatedVideo);
        LiveIndex createdLiveIndex = liveIndexService.createLiveIndex(liveIndex);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdLiveIndex);
    }

    // PUT: Update an existing LiveIndex using LiveIndexUpdateDto (request DTO only)
    @PutMapping("/{id}")
    public ResponseEntity<?> updateLiveIndex(@PathVariable Long id, @RequestBody @Valid LiveIndexCreateDto updateDto) {
        LiveIndex existingLiveIndex = liveIndexService.getLiveIndexById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "LiveIndex not found with id " + id));
        BeanUtils.copyProperties(updateDto, existingLiveIndex);
        // Update the related Video entity
        Video relatedVideo = videoService.getVideoById(updateDto.getVideoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Video not found with id " + updateDto.getVideoId()));
        existingLiveIndex.setNotLive(relatedVideo);
        liveIndexService.updateLiveIndex(id, existingLiveIndex);
        return ResponseEntity.ok(Map.of("message", "ok"));
    }

    // DELETE: Delete a LiveIndex by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLiveIndex(@PathVariable Long id) {
        liveIndexService.deleteLiveIndex(id);
        return ResponseEntity.noContent().build();
    }

}
