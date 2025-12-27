package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.Ad;
import lombok.Data;

@Data
public class AdResponseDTO {
    private Long id;
    private String adStart;
    private String adEnd;
    private int count;

    public static AdResponseDTO fromEntity(Ad ad) {
        AdResponseDTO dto = new AdResponseDTO();
        dto.setId(ad.getId());
        dto.setAdStart(ad.getAdStart());
        dto.setAdEnd(ad.getAdEnd());
        dto.setCount(ad.getCount());
        return dto;
    }
}
