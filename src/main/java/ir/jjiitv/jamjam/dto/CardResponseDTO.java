package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.Cards;
import ir.jjiitv.jamjam.entities.SerializedQuiz;
import lombok.Data;

@Data
public class CardResponseDTO {
    private Long id;
    private String title;
    private String timestampInput;
    private Integer timestampSeconds;
    private SerializedQuiz quiz;
    // Add additional fields as needed.

    public static CardResponseDTO fromEntity(Cards card) {
        CardResponseDTO dto = new CardResponseDTO();
        dto.setId(card.getId());
        dto.setTimestampInput(card.getTimestampInput());
        dto.setTimestampSeconds(card.getTimestampSeconds());
        dto.setTitle(card.getTitle());
        dto.setTitle(card.getTitle());
        dto.setQuiz(card.getQuiz());

        // Set additional fields here.
        return dto;
    }
}
