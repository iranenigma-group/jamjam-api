package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.LiveIndex;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class LiveIndexAdminDTO {
    private Long id;
    private String title;
    private String poster;
    private String posterUrl;
    private String posterMobile;
    private String posterMobileUrl;
    private LocalDateTime timer;
    private boolean repeatable;
    private String link;
    private int liveTime;
    private String daysOfWeek;

    private NotLiveDTO notLive;   // <-- nested object

    @Data
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class NotLiveDTO {
        private Long id;
        private String title;
    }

    public static LiveIndexAdminDTO fromEntity(LiveIndex liveIndex) {
        LiveIndexAdminDTO dto = new LiveIndexAdminDTO();
        dto.setId(liveIndex.getId());
        dto.setTitle(liveIndex.getTitle());
        dto.setPoster(liveIndex.getPoster());
        dto.setPosterUrl(liveIndex.getFullPoster());
        dto.setPosterMobile(liveIndex.getPosterMobile());
        dto.setPosterMobileUrl(liveIndex.getFullFilePosterMobile());
        dto.setTimer(liveIndex.getTimer());
        dto.setRepeatable(liveIndex.isRepeatable());
        dto.setLink(liveIndex.getLink());
        dto.setLiveTime(liveIndex.getLiveTime());
        dto.setDaysOfWeek(liveIndex.getDaysOfWeek());

        if (liveIndex.getNotLive() != null) {
            NotLiveDTO v = new NotLiveDTO();
            v.setId(liveIndex.getNotLive().getId());
            v.setTitle(liveIndex.getNotLive().getTitle());
            dto.setNotLive(v);
        }
        return dto;
    }
}
