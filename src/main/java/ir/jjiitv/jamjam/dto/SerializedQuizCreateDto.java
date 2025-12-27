package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Set;

@Data
public class SerializedQuizCreateDto {
    @NotBlank
    private String title;
    // Optional field for the poster image path or URL.
    private String poster;

    // A collection of Quiz IDs to link with this SerializedQuiz.
    private Set<Long> quizIds;

}
