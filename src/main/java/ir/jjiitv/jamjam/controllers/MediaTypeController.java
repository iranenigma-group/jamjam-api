package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.MediaTypeDTO;
import ir.jjiitv.jamjam.dto.MediaTypeWithVideosDTO;
import ir.jjiitv.jamjam.entities.MediaType;
import ir.jjiitv.jamjam.services.MediaTypeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class MediaTypeController {

    private final MediaTypeService mediaTypeService;

    public MediaTypeController(MediaTypeService mediaTypeService) {
        this.mediaTypeService = mediaTypeService;
    }

    // Equivalent to MediaTypeList: Lists all media types with basic information.
    @GetMapping("/mediatypes")
    public ResponseEntity<List<MediaTypeDTO>> getMediaTypes() {
        List<MediaType> mediaTypes = mediaTypeService.getAllMediaTypes();
        List<MediaTypeDTO> dtos = mediaTypes.stream()
                .map(MediaTypeDTO::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    // Equivalent to MediaTypeWithVideosListView: Lists media types along with their associated videos.
    //todo change this route
    
    @GetMapping("/mediatypes-with-videos")
    public ResponseEntity<List<MediaTypeWithVideosDTO>> getMediaTypesWithVideos() {
        List<MediaType> mediaTypes = mediaTypeService.getMediaTypesWithVideos();
        List<MediaTypeWithVideosDTO> dtos = mediaTypes.stream()
                .map(MediaTypeWithVideosDTO::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
}
