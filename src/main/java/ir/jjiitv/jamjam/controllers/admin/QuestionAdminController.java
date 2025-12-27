package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.QuestionCreateDto;
import ir.jjiitv.jamjam.dto.QuestionWithChoiceResponseDTO;
import ir.jjiitv.jamjam.entities.Question;
import ir.jjiitv.jamjam.entities.Quiz;
import ir.jjiitv.jamjam.services.QuestionService;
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
@RequestMapping("/admin/questions")
public class QuestionAdminController {
    @Autowired
    private QuestionService questionService;

    @Autowired
    private QuizService quizService; // Service to load the related Quiz entity

    @GetMapping
    @Transactional(readOnly = true)
    public ResponseEntity<Page<QuestionWithChoiceResponseDTO>> getAllQuestions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<QuestionWithChoiceResponseDTO> dtoPage =
                questionService.getAllQuestions(pageable, search)
                        .map(QuestionWithChoiceResponseDTO::fromEntity);

        return ResponseEntity.ok(dtoPage);
    }

    // GET: single item → DTO
    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    public ResponseEntity<QuestionWithChoiceResponseDTO> getQuestionById(@PathVariable Long id) {
        return questionService.getQuestionById(id)
                .map(QuestionWithChoiceResponseDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new Question using QuestionCreateDto (request DTO only)
    @PostMapping
    public ResponseEntity<Question> createQuestion(@RequestBody @Valid QuestionCreateDto createDto) {
        Question question = new Question();
        BeanUtils.copyProperties(createDto, question);
        // Load related Quiz entity based on quizId from DTO (the entity field is "choice")
        Quiz relatedQuiz = quizService.getById(createDto.getQuizId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Quiz not found with id " + createDto.getQuizId()));
        question.setChoice(relatedQuiz);
        Question createdQuestion = questionService.createQuestion(question);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdQuestion);
    }

    // PUT: Update an existing Question using QuestionUpdateDto (request DTO only)
    @PutMapping("/{id}")
    public ResponseEntity<Question> updateQuestion(@PathVariable Long id, @RequestBody @Valid QuestionCreateDto updateDto) {
        Question existingQuestion = questionService.getQuestionById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found with id " + id));
        BeanUtils.copyProperties(updateDto, existingQuestion);
        // Update the related Quiz entity based on quizId from DTO
        Quiz relatedQuiz = quizService.getById(updateDto.getQuizId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quiz not found with id " + updateDto.getQuizId()));
        existingQuestion.setChoice(relatedQuiz);
        Question updatedQuestion = questionService.updateQuestion(id, existingQuestion);
        return ResponseEntity.ok(updatedQuestion);
    }

    // DELETE: Delete a Question by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return ResponseEntity.noContent().build();
    }

}
