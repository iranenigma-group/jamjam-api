package ir.jjiitv.jamjam.dto;

import lombok.Data;

import java.util.List;

@Data

public class SerializedQuizResponseDTO {
    private Long id;
    private String title; // New field to store the full poster URL.
    private String poster;
    private String posterUrl;
    private List<QuizResponseDTO> quizzes;
}