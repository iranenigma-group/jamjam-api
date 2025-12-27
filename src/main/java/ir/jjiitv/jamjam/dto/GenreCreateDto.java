package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class GenreCreateDto {
    @NotBlank
    private String name;
    @NotBlank
    private String slug;

    private String cover;

    private Integer order = 1;

}
