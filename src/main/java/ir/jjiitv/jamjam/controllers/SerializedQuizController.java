package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.SerializedQuizResponseDTO;
import ir.jjiitv.jamjam.services.SerializedQuizService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
public class SerializedQuizController {

    private final SerializedQuizService serializedQuizService;

    public SerializedQuizController(SerializedQuizService serializedQuizService) {
        this.serializedQuizService = serializedQuizService;
    }

    // GET /api/serialized-quiz/ - List all serialized quizzes
    @GetMapping("/serialized-quiz")
    public ResponseEntity<List<SerializedQuizResponseDTO>> listSerializedQuizzes() {
        List<SerializedQuizResponseDTO> dtos = serializedQuizService.getAllSerializedQuizzes();
        return ResponseEntity.ok(dtos);
    }

    // GET /api/serialized-quiz/{id} - Retrieve a specific serialized quiz
    @GetMapping("/serialized-quiz/{id}")
    public ResponseEntity<SerializedQuizResponseDTO> getSerializedQuiz(@PathVariable Long id) {
        SerializedQuizResponseDTO dto = serializedQuizService.getSerializedQuizById(id);
        return ResponseEntity.ok(dto);
    }
}
