package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.VideoCreateDto;
import ir.jjiitv.jamjam.entities.*;
import ir.jjiitv.jamjam.services.*;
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

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/admin/videos")
public class VideoAdminController {
    @Autowired
    private VideoService videoService;
    @Autowired
    private GenreService genreService;
    @Autowired
    private PersonService personService;
    @Autowired
    private SerializedQuizService serializedQuizService;
    @Autowired
    private QuizService quizService;
    @Autowired
    private MediaTypeService mediaTypeService;

    // Retrieve a paginated list of videos
    @GetMapping
    public ResponseEntity<Page<Video>> getAllVideos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<Video> videos = videoService.getAllVideos(pageable, search);
        return ResponseEntity.ok(videos);
    }


    // Retrieve a single video by id
    @GetMapping("/{id}")
    public ResponseEntity<Video> getVideoById(@PathVariable Long id) {
        return videoService.getVideoById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Create a new video
    @PostMapping
    public ResponseEntity<Video> createVideo(@RequestBody @Valid VideoCreateDto dto) {
        Video video = new Video();
        BeanUtils.copyProperties(dto, video);
        // Example for many-to-many relationships: fetch related Persons for actors.
        if (dto.getActorIds() != null && !dto.getActorIds().isEmpty()) {
            List<Person> actors = personService.findAllByIds(dto.getActorIds());
            video.setActors(actors);
        }
// Do similarly for category, director, host, producer, writer:
        if (dto.getCategoryIds() != null && !dto.getCategoryIds().isEmpty()) {
            List<Genre> categories = genreService.findAllByIds(dto.getCategoryIds());
            video.setCategory(categories);
        }
        if (dto.getDirectorIds() != null && !dto.getDirectorIds().isEmpty()) {
            List<Person> directors = personService.findAllByIds(dto.getDirectorIds());
            video.setDirector(directors);
        }
        if (dto.getHostIds() != null && !dto.getHostIds().isEmpty()) {
            List<Person> hosts = personService.findAllByIds(dto.getHostIds());
            video.setHost(hosts);
        }
        if (dto.getProducerIds() != null && !dto.getProducerIds().isEmpty()) {
            List<Person> producers = personService.findAllByIds(dto.getProducerIds());
            video.setProducer(producers);
        }
        if (dto.getWriterIds() != null && !dto.getWriterIds().isEmpty()) {
            List<Person> writers = personService.findAllByIds(dto.getWriterIds());
            video.setWriter(writers);
        }

// For many-to-one relationships, fetch single related entities:
        MediaType type = mediaTypeService.getById(dto.getTypeId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "MediaType not found"));
        video.setType(type);

        if (dto.getSerialQuizId() != null) {
            SerializedQuiz serialQuiz = serializedQuizService.getById(dto.getSerialQuizId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "SerializedQuiz not found"));
            video.setSerialQuiz(serialQuiz);
        }

        if (dto.getSingleQuizId() != null) {
            Quiz singleQuiz = quizService.getById(dto.getSingleQuizId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quiz not found"));
            video.setSingleQuiz(singleQuiz);
        }

        Video createdVideo = videoService.createVideo(video);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdVideo);

    }

    @PutMapping("/{id}")
    public ResponseEntity<Video> updateVideo(@PathVariable Long id, @RequestBody @Valid VideoCreateDto dto) {
        Video existingVideo = videoService.getVideoById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Video not found"));
        // Copy simple properties from DTO to the existing video
        BeanUtils.copyProperties(dto, existingVideo);

        // Update many-to-many relationships
        if (dto.getActorIds() != null && !dto.getActorIds().isEmpty()) {
            List<Person> actors = personService.findAllByIds(dto.getActorIds());
            existingVideo.setActors(actors);
        }
        if (dto.getCategoryIds() != null && !dto.getCategoryIds().isEmpty()) {
            List<Genre> categories = genreService.findAllByIds(dto.getCategoryIds());
            existingVideo.setCategory(categories);
        }
        if (dto.getDirectorIds() != null && !dto.getDirectorIds().isEmpty()) {
            List<Person> directors = personService.findAllByIds(dto.getDirectorIds());
            existingVideo.setDirector(directors);
        }
        if (dto.getHostIds() != null && !dto.getHostIds().isEmpty()) {
            List<Person> hosts = personService.findAllByIds(dto.getHostIds());
            existingVideo.setHost(hosts);
        }
        if (dto.getProducerIds() != null && !dto.getProducerIds().isEmpty()) {
            List<Person> producers = personService.findAllByIds(dto.getProducerIds());
            existingVideo.setProducer(producers);
        }
        if (dto.getWriterIds() != null && !dto.getWriterIds().isEmpty()) {
            List<Person> writers = personService.findAllByIds(dto.getWriterIds());
            existingVideo.setWriter(writers);
        }

        // Update many-to-one relationship: MediaType
        MediaType type = mediaTypeService.getById(dto.getTypeId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "MediaType not found"));
        existingVideo.setType(type);

        // Update optional relationships: SerializedQuiz and Quiz
        if (dto.getSerialQuizId() != null) {
            SerializedQuiz serialQuiz = serializedQuizService.getById(dto.getSerialQuizId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "SerializedQuiz not found"));
            existingVideo.setSerialQuiz(serialQuiz);
        } else {
            existingVideo.setSerialQuiz(null);
        }
        if (dto.getSingleQuizId() != null) {
            Quiz singleQuiz = quizService.getById(dto.getSingleQuizId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quiz not found"));
            existingVideo.setSingleQuiz(singleQuiz);
        } else {
            existingVideo.setSingleQuiz(null);
        }

        // Call updateVideo with both the id and the updated video
        Video updatedVideo = videoService.updateVideo(id, existingVideo);
        return ResponseEntity.ok(updatedVideo);


    }

    // Delete a video
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVideo(@PathVariable Long id) {
        videoService.deleteVideo(id);
        return ResponseEntity.noContent().build();
    }

}
