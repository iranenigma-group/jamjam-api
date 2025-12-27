package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class QuestionCreateDto {
    @NotBlank
    private String question;

    // The correct answer number (1, 2, 3, or 4)
    @NotNull
    private Integer answer;

    // Optional choices; if not provided, defaults can be handled in service or DB
    private String one;
    private String two;
    private String three;
    private String four;

    // User provided input for the timestamp
    private String timestampInput;
    private String timestampSeconds;

// In many cases, timestampSeconds may be computed from timestampInput, so it's omitted in the DTO

    // Foreign key to Quiz; here the field name is quizId (maps to the entity field "choice")
    @NotNull
    private Long quizId;

}
