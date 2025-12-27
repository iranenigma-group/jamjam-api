package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SubtitleCreateDto {
    @NotBlank
    private String language;
    @NotBlank
    private String file;

    @NotNull
    private Long objectId;

}
