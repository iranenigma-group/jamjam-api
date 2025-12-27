package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.PictureAd;
import lombok.Data;

@Data
public class PictureAdResponseDTO {
    private Long id;
    private String title;
    private String timestampInput;
    private Integer timestampSeconds;
    private String ads;
    private Integer hold;
    private String imageUrl;
    private Long objectId; // Optional: ID of the associated object

    public static PictureAdResponseDTO fromEntity(PictureAd pictureAd) {
        PictureAdResponseDTO dto = new PictureAdResponseDTO();
        dto.setId(pictureAd.getId());
        dto.setTitle(pictureAd.getTitle());
        dto.setTimestampInput(pictureAd.getTimestampInput());
        dto.setTimestampSeconds(pictureAd.getTimestampSeconds());
        dto.setAds(pictureAd.getAds());
        dto.setHold(pictureAd.getHold());
//        dto.setImageUrl(pictureAd.getImageUrl());
        // If your associated entity (object) has a method getId(), you can set it; adjust the cast if necessary.
        if (pictureAd.getObject() != null) {
            // Assuming your associated entity is of type MyObject (or another type with getId())
            try {
                dto.setObjectId((pictureAd.getObject()).getId());
            } catch (ClassCastException e) {
                dto.setObjectId(null);
            }
        }
        return dto;
    }
}
