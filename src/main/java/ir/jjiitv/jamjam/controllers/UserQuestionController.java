package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.UserQuestionResponseDTO;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.services.UserQuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/auth")
public class UserQuestionController {

    private final UserQuestionService userQuestionService;

    public UserQuestionController(UserQuestionService userQuestionService) {
        this.userQuestionService = userQuestionService;
    }

    // GET /api/questions/ - List questions for the authenticated user.
    @GetMapping("/questions")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<UserQuestionResponseDTO>> listUserQuestions(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        List<UserQuestionResponseDTO> dtos = userQuestionService.getUserQuestions(user);
        return ResponseEntity.ok(dtos);
    }

    // POST /api/questions/ - Create a new user question.
    @PostMapping("/questions")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<UserQuestionResponseDTO> createUserQuestion(
            @RequestParam Long questionId,
            @RequestParam(required = false) Boolean attempted,
            @RequestParam(required = false) Boolean correct,
            Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        UserQuestionResponseDTO dto = userQuestionService.createUserQuestion(user, questionId, attempted, correct);
        return ResponseEntity.status(201).body(dto);
    }

    // GET /api/user-questions/{id}/ - Retrieve detail for a specific user question.
    @GetMapping("/user-questions/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<UserQuestionResponseDTO> getUserQuestionDetail(@PathVariable Long id, Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        UserQuestionResponseDTO dto = userQuestionService.getUserQuestionById(user, id);
        return ResponseEntity.ok(dto);
    }

    // PUT /api/user-questions/{id}/ - Update a specific user question.
    @PutMapping("/user-questions/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<UserQuestionResponseDTO> updateUserQuestion(
            @PathVariable Long id,
            @RequestParam(required = false) Long questionId,
            @RequestParam(required = false) Boolean attempted,
            @RequestParam(required = false) Boolean correct,
            Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        UserQuestionResponseDTO dto = userQuestionService.updateUserQuestion(user, id, questionId, attempted, correct);
        return ResponseEntity.ok(dto);
    }

    // DELETE /api/user-questions/{id} - Delete a specific user question.
    @DeleteMapping("/user-questions/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> deleteUserQuestion(@PathVariable Long id, Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        userQuestionService.deleteUserQuestion(user, id);
        return ResponseEntity.noContent().build();
    }
}
