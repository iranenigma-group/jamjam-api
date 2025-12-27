package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.LiveIndex;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class LiveIndexResponseDTO {
    private Long id;
    private String title;
    private String posterUrl;
    private String posterMobileUrl;
    private LocalDateTime timer;
    private boolean repeatable;
    private String link;
    private int liveTime;
    private String daysOfWeek;
    private Long notLiveId;

    public static LiveIndexResponseDTO fromEntity(LiveIndex liveIndex) {
        LiveIndexResponseDTO dto = new LiveIndexResponseDTO();
        dto.setId(liveIndex.getId());
        dto.setTitle(liveIndex.getTitle());
        dto.setPosterUrl(liveIndex.getFullPoster());
        dto.setPosterMobileUrl(liveIndex.getFullFilePosterMobile());
        dto.setTimer(liveIndex.getTimer());
        dto.setRepeatable(liveIndex.isRepeatable());
        dto.setLink(liveIndex.getLink());
        dto.setLiveTime(liveIndex.getLiveTime());
        dto.setDaysOfWeek(liveIndex.getDaysOfWeek());
        if (liveIndex.getNotLive() != null) {
            dto.setNotLiveId(liveIndex.getNotLive().getId());
        }
        return dto;
    }
}
