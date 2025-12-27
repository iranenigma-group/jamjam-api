package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.MovingAd;
import lombok.Data;

@Data
public class MovingAdResponseDTO {
    private Long id;
    private String title;
    private String text;
    private String timestampInput;
    private Integer timestampSeconds;
    private Long linkId; // ID from the associated link entity

    public static MovingAdResponseDTO fromEntity(MovingAd movingAd) {
        MovingAdResponseDTO dto = new MovingAdResponseDTO();
        dto.setId(movingAd.getId());
        dto.setTitle(movingAd.getTitle());
        dto.setText(movingAd.getText());
        dto.setTimestampInput(movingAd.getTimestampInput());
        dto.setTimestampSeconds(movingAd.getTimestampSeconds());
        if(movingAd.getObject() != null) {
            // Assuming the link entity has an 'id' field.
            dto.setLinkId(movingAd.getObject().getId());
        }
        return dto;
    }
}
