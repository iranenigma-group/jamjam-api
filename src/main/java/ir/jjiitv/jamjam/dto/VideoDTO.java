package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.Video;
import lombok.Data;

@Data
public class VideoDTO {
    private Long id;
    private String title;
    private String poster;
    private String posterUrl;
    private String posterMobileUrl;
    private String trailer;
    private String trailerUrl;

    public static VideoDTO fromEntity(Video video) {
        VideoDTO dto = new VideoDTO();
        dto.setId(video.getId());
        dto.setTitle(video.getTitle());
        dto.setPoster(video.getPoster());
        dto.setPosterUrl(video.getFullPoster());
        dto.setTrailer(video.getTrailer());
        dto.setPosterMobileUrl(video.getFullFilePosterMobile());
        return dto;
    }
}
