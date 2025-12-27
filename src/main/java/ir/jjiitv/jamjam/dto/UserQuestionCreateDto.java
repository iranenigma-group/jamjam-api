package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserQuestionCreateDto {
    @NotNull
    private Boolean attempted;

    @NotNull
    private Boolean correct;

    @NotNull
    private Long questionId;

    @NotNull
    private Long userId;

}
