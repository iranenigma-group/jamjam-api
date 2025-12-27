package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.UserQuestion;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserQuestionWithQuestionResponseDTO {
    private Long id;
    private Long questionId;
    private Boolean attempted;
    private Boolean correct;
    private LocalDateTime timestamp;
    private LocalDateTime createdAt;

    // NEW: embed the user
    private UserResponseDTO user;

    // Nested question with choice (your existing DTO)
    private QuestionWithChoiceResponseDTO question;

    public static UserQuestionWithQuestionResponseDTO fromEntity(UserQuestion uq) {
        return fromEntity(uq, null);
    }

    public static UserQuestionWithQuestionResponseDTO fromEntity(UserQuestion uq, Long latestQuestionId) {
        UserQuestionWithQuestionResponseDTO dto = new UserQuestionWithQuestionResponseDTO();
        dto.setId(uq.getId());

        if (uq.getQuestion() != null) {
            Long qid = uq.getQuestion().getId();
            dto.setQuestionId(qid);
            dto.setQuestion(QuestionWithChoiceResponseDTO.fromEntity(uq.getQuestion()));
        }

        // NEW: map user if present
        if (uq.getUser() != null) {
            dto.setUser(UserResponseDTO.fromEntity(uq.getUser()));
        }

        dto.setAttempted(uq.getAttempted());
        dto.setCorrect(uq.getCorrect());
        dto.setTimestamp(uq.getTimestamp());
        dto.setCreatedAt(uq.getCreatedAt());
        return dto;
    }
}
