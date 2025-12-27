package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class QuizCreateDto {
    @NotBlank
    private String category;

    private Integer timer = 5;

    private String videoObject;

    private String poster;

}
