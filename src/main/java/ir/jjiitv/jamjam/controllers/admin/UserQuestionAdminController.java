package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.UserQuestionCreateDto;
import ir.jjiitv.jamjam.dto.UserQuestionWithQuestionResponseDTO;
import ir.jjiitv.jamjam.entities.UserQuestion;
import ir.jjiitv.jamjam.entities.Question;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.services.UserQuestionService;
import ir.jjiitv.jamjam.services.QuestionService;
import ir.jjiitv.jamjam.services.UserService;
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
@RequestMapping("/admin/userquestions")
public class UserQuestionAdminController {
    @Autowired
    private UserQuestionService userQuestionService;

    @Autowired
    private QuestionService questionService;

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<Page<UserQuestionWithQuestionResponseDTO>> getAllUserQuestions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<UserQuestion> userQuestions = userQuestionService.getAllUserQuestions(pageable, search);

        // If later you compute latestQuestionId per user, replace the lambda body to call:
        // Long latestId = userQuestionService.getLatestQuestionIdForUser(uq.getUser().getId());
        Page<UserQuestionWithQuestionResponseDTO> dtoPage =
                userQuestions.map(uq -> UserQuestionWithQuestionResponseDTO.fromEntity(uq));

        return ResponseEntity.ok(dtoPage);
    }

    // GET: single by id → DTO
    @GetMapping("/{id}")
    public ResponseEntity<UserQuestionWithQuestionResponseDTO> getUserQuestionById(@PathVariable Long id) {
        return userQuestionService.getUserQuestionById(id)
                .map(uq -> UserQuestionWithQuestionResponseDTO.fromEntity(uq))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new UserQuestion using UserQuestionCreateDto (request DTO only)
    @PostMapping
    public ResponseEntity<UserQuestion> createUserQuestion(@RequestBody @Valid UserQuestionCreateDto createDto) {
        UserQuestion userQuestion = new UserQuestion();
        // Copy basic properties from DTO
        BeanUtils.copyProperties(createDto, userQuestion);
        // Load the related Question entity using questionId from the DTO
        Question relatedQuestion = questionService.getQuestionById(createDto.getQuestionId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Question not found with id " + createDto.getQuestionId()));
        userQuestion.setQuestion(relatedQuestion);
        // Load the related User entity using userId from the DTO
        User relatedUser = userService.getUserById(createDto.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "User not found with id " + createDto.getUserId()));
        userQuestion.setUser(relatedUser);
        UserQuestion createdUserQuestion = userQuestionService.createUserQuestion(userQuestion);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUserQuestion);
    }

    // PUT: Update an existing UserQuestion using UserQuestionUpdateDto (request DTO only)
    @PutMapping("/{id}")
    public ResponseEntity<UserQuestion> updateUserQuestion(@PathVariable Long id, @RequestBody @Valid UserQuestionCreateDto updateDto) {
        UserQuestion existingUserQuestion = userQuestionService.getUserQuestionById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "UserQuestion not found with id " + id));
        // Copy properties from DTO to the existing entity
        BeanUtils.copyProperties(updateDto, existingUserQuestion);
        // Update related Question entity
        Question relatedQuestion = questionService.getQuestionById(updateDto.getQuestionId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Question not found with id " + updateDto.getQuestionId()));
        existingUserQuestion.setQuestion(relatedQuestion);
        // Update related User entity
        User relatedUser = userService.getUserById(updateDto.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "User not found with id " + updateDto.getUserId()));
        existingUserQuestion.setUser(relatedUser);
        UserQuestion updatedUserQuestion = userQuestionService.updateUserQuestion(id, existingUserQuestion);
        return ResponseEntity.ok(updatedUserQuestion);
    }

    // DELETE: Delete a UserQuestion by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserQuestion(@PathVariable Long id) {
        userQuestionService.deleteUserQuestion(id);
        return ResponseEntity.noContent().build();
    }

}
