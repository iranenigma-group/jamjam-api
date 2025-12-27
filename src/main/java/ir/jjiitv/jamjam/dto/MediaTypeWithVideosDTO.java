package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.MediaType;

import java.util.stream.Collectors;
import java.util.List;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class MediaTypeWithVideosDTO {
    private Long id;
    private String title;
    private String coverUrl;
    private Boolean homepage;
    private String slug;
    private Integer ordering;
    private List<VideoDTO> videos;

    public static MediaTypeWithVideosDTO fromEntity(MediaType mediaType) {
        MediaTypeWithVideosDTO dto = new MediaTypeWithVideosDTO();
        dto.setId(mediaType.getId());
        dto.setTitle(mediaType.getTitle());
        dto.setCoverUrl(mediaType.getFullCover());
        dto.setHomepage(mediaType.getHomepage());
        dto.setSlug(mediaType.getSlug());
        dto.setOrdering(mediaType.getOrdering());
        // Limit to only 12 videos per media type
        if (mediaType.getVideos() != null) {
            dto.setVideos(
                    mediaType.getVideos()
                            .stream()
                            .filter(video -> video.getBroadcastDate() != null && !video.getBroadcastDate().isAfter(LocalDateTime.now()))
                            .limit(12)
                            .map(VideoDTO::fromEntity)
                            .collect(Collectors.toList())
            );
        }
        return dto;
    }
}
