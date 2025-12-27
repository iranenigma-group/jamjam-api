package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MovingAdCreateDto {
    @NotBlank
    private String title;

    @NotBlank
    private String text;

    @NotBlank
    private String timestampInput;
    private String timestampSeconds;


// timestampSeconds is computed from timestampInput on the backend if needed

    @NotNull
    private Long objectId;

}
