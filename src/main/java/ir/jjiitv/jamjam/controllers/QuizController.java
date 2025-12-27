package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.QuizResponseDTO;
import ir.jjiitv.jamjam.entities.Quiz;
import ir.jjiitv.jamjam.services.QuizService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/quizzes")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    // GET /api/quizzes/ : Lists all quizzes.
    @GetMapping
    public ResponseEntity<List<QuizResponseDTO>> listQuizzes() {
        List<Quiz> quizzes = quizService.getAllQuizzes();
        List<QuizResponseDTO> dtos = quizzes.stream()
                .map(QuizResponseDTO::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    // GET /api/quizzes/{id} : Retrieves quiz detail.
    @GetMapping("/{id}")
    public ResponseEntity<QuizResponseDTO> quizDetail(@PathVariable Long id) {
        Quiz quiz = quizService.getQuizById(id);
        QuizResponseDTO dto = QuizResponseDTO.fromEntity(quiz);
        return ResponseEntity.ok(dto);
    }
}
