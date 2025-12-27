package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.UserQuestion;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserQuestionResponseDTO {
    private Long id;
    private Long questionId;
    private Boolean attempted;
    private Boolean correct;
    private LocalDateTime timestamp;
    private Long currentQuestion;  // same as questionId
    private Long latestQuestionId;

    /**
     * Converts a UserQuestion entity to its response DTO.
     * @param uq the UserQuestion entity
     * @param latestQuestionId the latest question id for the user (pre-computed)
     * @return the response DTO
     */
    public static UserQuestionResponseDTO fromEntity(UserQuestion uq, Long latestQuestionId) {
        UserQuestionResponseDTO dto = new UserQuestionResponseDTO();
        dto.setId(uq.getId());
        if (uq.getQuestion() != null) {
            Long qid = uq.getQuestion().getId();
            dto.setQuestionId(qid);
            dto.setCurrentQuestion(qid);
        }
        dto.setAttempted(uq.getAttempted());
        dto.setCorrect(uq.getCorrect());
        dto.setTimestamp(uq.getTimestamp());
        dto.setLatestQuestionId(latestQuestionId);
        return dto;
    }
}
