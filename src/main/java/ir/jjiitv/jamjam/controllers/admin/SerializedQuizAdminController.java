package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.SerializedQuizAdminResponseDTO;
import ir.jjiitv.jamjam.dto.SerializedQuizCreateDto;
import ir.jjiitv.jamjam.entities.Quiz;
import ir.jjiitv.jamjam.entities.SerializedQuiz;
import ir.jjiitv.jamjam.services.QuizService;
import ir.jjiitv.jamjam.services.SerializedQuizService;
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

import java.util.HashSet;
import java.util.Set;

@RestController
@RequestMapping("/admin/serialized_quizzes")
public class SerializedQuizAdminController {
    @Autowired
    private SerializedQuizService serializedQuizService;

    @Autowired
    private QuizService quizService;

    // GET: Retrieve paginated list of SerializedQuiz entities sorted by descending createdAt,
// with an optional search parameter (searching by title)
    @GetMapping
    public ResponseEntity<Page<SerializedQuizAdminResponseDTO>> getAllSerializedQuizzes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<SerializedQuizAdminResponseDTO> dtoPage = serializedQuizService
                .getAllSerializedQuizzes(pageable, search)
                .map(sq -> SerializedQuizAdminResponseDTO.fromEntity(sq));

        return ResponseEntity.ok(dtoPage);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SerializedQuizAdminResponseDTO> getSerializedQuizById(@PathVariable Long id) {
        return serializedQuizService.getById(id)
                .map(sq -> SerializedQuizAdminResponseDTO.fromEntity(sq))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new SerializedQuiz using SerializedQuizCreateDto (request DTO only)
    @PostMapping
    public ResponseEntity<SerializedQuiz> createSerializedQuiz(@RequestBody @Valid SerializedQuizCreateDto createDto) {
        SerializedQuiz serializedQuiz = new SerializedQuiz();
        // Copy simple fields from the DTO
        BeanUtils.copyProperties(createDto, serializedQuiz);

        // Load the Quiz entities based on the set of quiz IDs from the DTO
        Set<Long> quizIds = createDto.getQuizIds();
        Set<Quiz> quizzes = new HashSet<>();
        if (quizIds != null && !quizIds.isEmpty()) {
            for (Long quizId : quizIds) {
                Quiz quiz = quizService.getById(quizId)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                                "Quiz not found with id " + quizId));
                quizzes.add(quiz);
            }
        }
        serializedQuiz.setChoice(quizzes);
        SerializedQuiz createdSerializedQuiz = serializedQuizService.createSerializedQuiz(serializedQuiz);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdSerializedQuiz);
    }

    // PUT: Update an existing SerializedQuiz using SerializedQuizUpdateDto (request DTO only)
    @PutMapping("/{id}")
    public ResponseEntity<SerializedQuiz> updateSerializedQuiz(@PathVariable Long id,
                                                               @RequestBody @Valid SerializedQuizCreateDto updateDto) {
        SerializedQuiz existingSerializedQuiz = serializedQuizService.getById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "SerializedQuiz not found with id " + id));
        BeanUtils.copyProperties(updateDto, existingSerializedQuiz);
        // Update the Quiz relationships based on the provided quiz IDs
        Set<Long> quizIds = updateDto.getQuizIds();
        Set<Quiz> quizzes = new HashSet<>();
        if (quizIds != null && !quizIds.isEmpty()) {
            for (Long quizId : quizIds) {
                Quiz quiz = quizService.getById(quizId)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                                "Quiz not found with id " + quizId));
                quizzes.add(quiz);
            }
        }
        existingSerializedQuiz.setChoice(quizzes);
        SerializedQuiz updatedSerializedQuiz = serializedQuizService.updateSerializedQuiz(id, existingSerializedQuiz);
        return ResponseEntity.ok(updatedSerializedQuiz);
    }

    // DELETE: Delete a SerializedQuiz by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSerializedQuiz(@PathVariable Long id) {
        serializedQuizService.deleteSerializedQuiz(id);
        return ResponseEntity.noContent().build();
    }

}
