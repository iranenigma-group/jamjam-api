package ir.jjiitv.jamjam.dto;
import ir.jjiitv.jamjam.entities.Object;
import lombok.Data;
import java.util.List;

// This DTO contains the basic fields from your ObjectSerializer plus related fields.
@Data
public class ObjectResponseDTO {
    private Long id;
    private String title;
    private String videoObject;
    private String videoObjectUrl;
    private List<SubtitleResponseDTO> subtitles; // Assuming you have this DTO

    private MidrollResponseDTO midroll;
    private CardResponseDTO cards;
    private PictureAdResponseDTO pictureMatch;
    private MovingAdResponseDTO movingad;
    private AdResponseDTO ad;

    // Static factory method to build the DTO from the entity and its related data.
    public static ObjectResponseDTO fromEntity(
            Object obj,
            MidrollResponseDTO midroll,
            CardResponseDTO cards,
            PictureAdResponseDTO pictureMatch,
            MovingAdResponseDTO movingad,
            AdResponseDTO ad) {
        ObjectResponseDTO dto = new ObjectResponseDTO();
        dto.setId(obj.getId());
        dto.setTitle(obj.getTitle());
        dto.setVideoObject(obj.getVideoObject());
        dto.setVideoObjectUrl(obj.getFullVideoObject());
        dto.setSubtitles(SubtitleResponseDTO.fromEntities(obj.getSubtitles()));
        dto.setMidroll(midroll);
        dto.setCards(cards);
        dto.setPictureMatch(pictureMatch);
        dto.setMovingad(movingad);
        dto.setAd(ad);
        return dto;
    }
}
