package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MediaTypeCreateDto {
    @NotBlank
    private String title;
    private String cover;

    @NotNull
    private Boolean homepage;

    @NotBlank
    private String slug;

    @NotNull
    private Integer ordering;

}
