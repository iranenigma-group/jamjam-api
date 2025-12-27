package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.Midroll;
import lombok.Data;

@Data
public class MidrollResponseDTO {
    private Long id;
    private String title;
    private String timestampInput;
    private Integer timestampSeconds;
    private String ads;

    public static MidrollResponseDTO fromEntity(Midroll midroll) {
        MidrollResponseDTO dto = new MidrollResponseDTO();
        dto.setId(midroll.getId());
        dto.setTitle(midroll.getTitle());
        dto.setTimestampInput(midroll.getTimestampInput());
        dto.setTimestampSeconds(midroll.getTimestampSeconds());
        dto.setAds(midroll.getAds());
        return dto;
    }
}
