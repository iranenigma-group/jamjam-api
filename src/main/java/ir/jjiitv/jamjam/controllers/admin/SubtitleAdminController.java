package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.AdminObjectResponseDTO;
import ir.jjiitv.jamjam.dto.SubtitleCreateDto;
import ir.jjiitv.jamjam.dto.AdminSubtitleResponseDTO;
import ir.jjiitv.jamjam.entities.Subtitle;
import ir.jjiitv.jamjam.entities.Object; // Make sure this refers to your entity (consider renaming to avoid confusion with java.lang.Object) 
import ir.jjiitv.jamjam.services.SubtitleService;
import ir.jjiitv.jamjam.services.ObjectService; // Service to load the related Object entity 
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
@RequestMapping("/admin/subtitles")

public class SubtitleAdminController {
    @Autowired
    private SubtitleService subtitleService;

    @Autowired
    private ObjectService objectService; // Used to load the related Object entity


    @GetMapping
    public ResponseEntity<Page<AdminSubtitleResponseDTO>> getAllSubtitles(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Subtitle> subtitles = subtitleService.getAllSubtitles(pageable, search);

        Page<AdminSubtitleResponseDTO> dtoPage = subtitles.map(subtitle -> {
            AdminSubtitleResponseDTO dto = new AdminSubtitleResponseDTO();
            BeanUtils.copyProperties(subtitle, dto);

            // fileUrl from entity helper
            dto.setFileUrl(subtitle.getFullFile());

            // object + nested video
            var obj = subtitle.getObject();
            if (obj != null) {
                AdminObjectResponseDTO objectDto = new AdminObjectResponseDTO();
                objectDto.setId(obj.getId());
                objectDto.setTitle(obj.getTitle());

                var video = obj.getVideo();
                if (video != null) {
                    objectDto.setVideo(new AdminObjectResponseDTO.Video(
                            video.getId(),
                            video.getTitle()
                    ));
                }

                dto.setObject(objectDto);
            }

            return dto;
        });

        return ResponseEntity.ok(dtoPage);
    }


    @GetMapping("/{id}")
    public ResponseEntity<AdminSubtitleResponseDTO> getSubtitleById(@PathVariable Long id) {
        return subtitleService.getSubtitleById(id).map(subtitle -> {
            AdminSubtitleResponseDTO dto = new AdminSubtitleResponseDTO();

            // Copy simple fields
            BeanUtils.copyProperties(subtitle, dto);

            // Build fileUrl from entity helper
            dto.setFileUrl(subtitle.getFullFile());

            // ---- object + nested video ----
            var obj = subtitle.getObject();
            if (obj != null) {
                AdminObjectResponseDTO objectDto = new AdminObjectResponseDTO();
                objectDto.setId(obj.getId());
                objectDto.setTitle(obj.getTitle());

                if (obj.getVideo() != null) {
                    objectDto.setVideo(new AdminObjectResponseDTO.Video(
                            obj.getVideo().getId(),
                            obj.getVideo().getTitle()
                    ));
                }

                dto.setObject(objectDto);
            }

            return dto;
        }).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }




    // POST: Create a new Subtitle using SubtitleCreateDto (request DTO only)
    @PostMapping
    public ResponseEntity<Subtitle> createSubtitle(@RequestBody @Valid SubtitleCreateDto createDto) {
        Subtitle subtitle = new Subtitle();
        // Copy simple properties from DTO to entity
        BeanUtils.copyProperties(createDto, subtitle);
        // Load the related Object entity using the provided objectId
        Object relatedObject = objectService.getObjectById(createDto.getObjectId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Object not found with id " + createDto.getObjectId()));
        subtitle.setObject(relatedObject);
        Subtitle createdSubtitle = subtitleService.createSubtitle(subtitle);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdSubtitle);
    }

    // PUT: Update an existing Subtitle using SubtitleCreateDto (request DTO only)
    @PutMapping("/{id}")
    public ResponseEntity<Subtitle> updateSubtitle(@PathVariable Long id, @RequestBody @Valid SubtitleCreateDto
            updateDto) {
        Subtitle existingSubtitle = subtitleService.getSubtitleById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Subtitle not found with id " + id));
        // Update simple properties
        BeanUtils.copyProperties(updateDto, existingSubtitle);
        // Update the related Object entity
        Object relatedObject = objectService.getObjectById(updateDto.getObjectId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Object not found with id " + updateDto.getObjectId()));
        existingSubtitle.setObject(relatedObject);
        Subtitle updatedSubtitle = subtitleService.updateSubtitle(id, existingSubtitle);
        return ResponseEntity.ok(updatedSubtitle);
    }

    // DELETE: Delete a Subtitle by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSubtitle(@PathVariable Long id) {
        subtitleService.deleteSubtitle(id);
        return ResponseEntity.noContent().build();
    }

}
