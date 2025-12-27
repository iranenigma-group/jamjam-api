package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.SerializedQuiz;
import ir.jjiitv.jamjam.entities.Quiz;
import lombok.Data;

import java.util.List;
import java.util.stream.Collectors;

@Data
public class SerializedQuizAdminResponseDTO {
    private Long id;
    private String title;
    private String poster;     // raw value from DB
    private String posterUrl;  // resolved (full) URL
    private List<QuizResponseDTO> choice;

    public static SerializedQuizAdminResponseDTO fromEntity(SerializedQuiz sq) {
        SerializedQuizAdminResponseDTO dto = new SerializedQuizAdminResponseDTO();
        dto.setId(sq.getId());
        dto.setTitle(sq.getTitle());
        dto.setPoster(sq.getPoster());
        dto.setPosterUrl(sq.getFullPoster());

        if (sq.getChoice() != null) {
            dto.setChoice(
                    sq.getChoice().stream()
                            .map(QuizResponseDTO::fromEntity)
                            .collect(Collectors.toList())
            );
        }
        return dto;
    }
}
