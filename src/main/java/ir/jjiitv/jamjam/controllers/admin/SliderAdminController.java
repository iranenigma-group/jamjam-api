package ir.jjiitv.jamjam.controllers.admin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import ir.jjiitv.jamjam.dto.SliderCreateDto;
import ir.jjiitv.jamjam.entities.Video;
import ir.jjiitv.jamjam.services.SliderService;
import ir.jjiitv.jamjam.services.VideoService;
import ir.jjiitv.jamjam.entities.Slider;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/admin/sliders")

@Service
public class SliderAdminController {
    @Autowired
    private SliderService sliderService;

    @Autowired
    private VideoService videoService;

    // GET: Retrieve a paginated list of Sliders sorted by descending createdAt,
// with an optional search parameter (searching in title, summary, or Video's title)
    @GetMapping
    public ResponseEntity<Page<Slider>> getAllSliders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Slider> sliders = sliderService.getAllSliders(pageable, search);
        return ResponseEntity.ok(sliders);
    }

    // GET: Retrieve a single Slider by id
    @GetMapping("/{id}")
    public ResponseEntity<Slider> getSliderById(@PathVariable Long id) {
        return sliderService.getSliderById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new Slider using SliderCreateDto (request DTO only)
    @PostMapping
    public ResponseEntity<Slider> createSlider(@RequestBody @Valid SliderCreateDto createDto) {
        Slider slider = new Slider();
        BeanUtils.copyProperties(createDto, slider);
        // Load the related Video entity based on linkId from the DTO
        Video relatedVideo = videoService.getVideoById(createDto.getLinkId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Video not found with id " + createDto.getLinkId()));
        slider.setLink(relatedVideo);
        Slider createdSlider = sliderService.createSlider(slider);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdSlider);
    }

    // PUT: Update an existing Slider using SliderUpdateDto (request DTO only)
    @PutMapping("/{id}")
    public ResponseEntity<Slider> updateSlider(@PathVariable Long id, @RequestBody @Valid SliderCreateDto updateDto) {
        Slider existingSlider = sliderService.getSliderById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Slider not found with id " + id));
        BeanUtils.copyProperties(updateDto, existingSlider);
        // Update the related Video entity based on linkId from the DTO
        Video relatedVideo = videoService.getVideoById(updateDto.getLinkId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Video not found with id " + updateDto.getLinkId()));
        existingSlider.setLink(relatedVideo);
        Slider updatedSlider = sliderService.updateSlider(id, existingSlider);
        return ResponseEntity.ok(updatedSlider);
    }

    // DELETE: Delete a Slider by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSlider(@PathVariable Long id) {
        sliderService.deleteSlider(id);
        return ResponseEntity.noContent().build();
    }

}
