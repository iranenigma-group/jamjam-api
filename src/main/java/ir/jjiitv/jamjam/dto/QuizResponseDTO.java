package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.Quiz;
import lombok.Data;
import java.util.List;
import java.util.stream.Collectors;

@Data
public class QuizResponseDTO {
    private Long id;
    private String category;
    private Integer timer;
    private String videoObject;
    private String videoObjectUrl;
    private String poster;
    private String posterUrl;
    private List<QuestionResponseDTO> questionSet;  // New field for the related questions

    public static QuizResponseDTO fromEntity(Quiz quiz) {
        QuizResponseDTO dto = new QuizResponseDTO();
        dto.setId(quiz.getId());
        dto.setCategory(quiz.getCategory());
        dto.setTimer(quiz.getTimer());
        dto.setVideoObject(quiz.getVideoObject());
        dto.setVideoObjectUrl(quiz.getFullVideoObject());
        dto.setPoster(quiz.getPoster());
        dto.setPosterUrl(quiz.getFullPoster());

        // Map each Question entity in the quiz's question_set to a QuestionResponseDTO
        dto.setQuestionSet(quiz.getQuestion_set()
                .stream()
                .map(QuestionResponseDTO::fromEntity)
                .collect(Collectors.toList()));

        return dto;
    }
}
