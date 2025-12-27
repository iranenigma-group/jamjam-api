package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.QuizCreateDto;
import ir.jjiitv.jamjam.dto.QuizResponseDTO;
import ir.jjiitv.jamjam.entities.Quiz;
import ir.jjiitv.jamjam.services.QuizService;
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
import org.springframework.transaction.annotation.Transactional;

@RestController
@RequestMapping("/admin/quizzes")
public class QuizAdminController {
    @Autowired
    private QuizService quizService;

    // GET: Retrieve paginated list of Quizzes sorted by descending createdAt with an optional search parameter (by category)
    @GetMapping
    @Transactional(readOnly = true) // keeps session open while mapping to avoid LazyInitialization
    public ResponseEntity<Page<QuizResponseDTO>> getAllQuizzes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());

        Page<Quiz> quizzes = quizService.getAllQuizzes(pageable, search);
        Page<QuizResponseDTO> dtoPage = quizzes.map(QuizResponseDTO::fromEntity);

        return ResponseEntity.ok(dtoPage);
    }

    // GET: Retrieve a single Quiz by id
    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    public ResponseEntity<QuizResponseDTO> getQuizById(@PathVariable Long id) {
        return quizService.getById(id)
                .map(QuizResponseDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    // POST: Create a new Quiz using QuizCreateDto (request DTO only)
    @PostMapping
    public ResponseEntity<Quiz> createQuiz(@RequestBody @Valid QuizCreateDto createDto) {
        Quiz quiz = new Quiz();
        BeanUtils.copyProperties(createDto, quiz);
        Quiz createdQuiz = quizService.createQuiz(quiz);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdQuiz);
    }

    // PUT: Update an existing Quiz using QuizUpdateDto (request DTO only)
    @PutMapping("/{id}")
    public ResponseEntity<Quiz> updateQuiz(@PathVariable Long id, @RequestBody @Valid QuizCreateDto updateDto) {
        Quiz existingQuiz = quizService.getById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found with id " + id));
        BeanUtils.copyProperties(updateDto, existingQuiz);
        Quiz updatedQuiz = quizService.updateQuiz(id, existingQuiz);
        return ResponseEntity.ok(updatedQuiz);
    }

    // DELETE: Delete a Quiz by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuiz(@PathVariable Long id) {
        quizService.deleteQuiz(id);
        return ResponseEntity.noContent().build();
    }

}
