package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.VideoResponseDTO;
import ir.jjiitv.jamjam.entities.MediaType;
import ir.jjiitv.jamjam.entities.Object;
import ir.jjiitv.jamjam.entities.Video;
import ir.jjiitv.jamjam.services.MediaTypeService;
import ir.jjiitv.jamjam.services.ObjectService;
import ir.jjiitv.jamjam.services.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
public class VideoController {

    @Autowired
    private VideoService videoService;

    @Autowired
    private ObjectService objectService;

    @Autowired
    private MediaTypeService mediaTypeService;

    @GetMapping("/videos")
    public ResponseEntity<Page<Video>> getVideos(
            @RequestParam(required = false) String type,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<Video> videos;

        if (type == null || type.isBlank()) {
            // No type filter → return all videos
            videos = videoService.getVideos(null, page, size);
        } else {
            // Look up the MediaType by slug, or 404 if absent
            MediaType media = mediaTypeService.getBySlug(type)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "No media type found for slug: “" + type + "”"
                    ));

            videos = videoService.getVideos(media.getId(), page, size);
        }

        return ResponseEntity.ok(videos);
    }


    @GetMapping("/videos/{id}")
    public ResponseEntity<VideoResponseDTO> getVideoDetail(@PathVariable Long id) {
        Video video = videoService.getVideoDetail(id);
        List<Object> connectedObjects = objectService.getObjectsByVideo(video);
        List<Video> relatedVideos = videoService.getRelatedVideos(video);
        VideoResponseDTO dto = VideoResponseDTO.fromEntity(video, connectedObjects, relatedVideos);
        return ResponseEntity.ok(dto);
    }

    // GET /api/videos/search – Dynamically filters videos based on query parameters
    @GetMapping("/videos/search")
    public ResponseEntity<Page<Video>> searchVideos(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Integer type,
            @RequestParam(required = false) Double score,
            @RequestParam(required = false) Integer date,
            @RequestParam(required = false) String category,
            @RequestParam(required = false, name = "audience_age") Integer audienceAge,
            @RequestParam(required = false) String country,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<Video> results = videoService.searchVideos(title, type, score, date, category, audienceAge, country, page, size);
        return ResponseEntity.ok(results);
    }
}
