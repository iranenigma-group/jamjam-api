package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CardsCreateDto {
    @NotBlank
    private String title;
    // Optional field – provided by the user as the input timestamp (e.g., "M:SS")
    private String timestampInput;

    private String timestampSeconds;

    // Foreign key references
    @NotNull
    private Long objectId;

    @NotNull
    private Long quizId;

}
