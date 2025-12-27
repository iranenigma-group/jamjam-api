package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CommentCreateDto {
    @NotBlank
    private String body;
    // Allow updating the active flag as well
    private boolean active;

    @NotNull
    private Long userId;

    @NotNull
    private Long videoId;

}
