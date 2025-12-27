package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.MediaType;
import lombok.Data;

@Data
public class MediaTypeDTO {
    private Long id;
    private String title;
    private String cover;
    private Boolean homepage;
    private String slug;
    private Integer ordering;

    public static MediaTypeDTO fromEntity(MediaType mediaType) {
        MediaTypeDTO dto = new MediaTypeDTO();
        dto.setId(mediaType.getId());
        dto.setTitle(mediaType.getTitle());
        dto.setCover(mediaType.getCover());
        dto.setHomepage(mediaType.getHomepage());
        dto.setSlug(mediaType.getSlug());
        dto.setOrdering(mediaType.getOrdering());
        return dto;
    }
}
