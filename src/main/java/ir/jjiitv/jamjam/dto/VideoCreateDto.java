package ir.jjiitv.jamjam.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class VideoCreateDto {
    @NotBlank
    private String title;
    private Boolean isMovie = false;
    private String summary;
    private String language = "فارسی";
    private String imdbLink;
    private String imdbScore;
    private Integer date;
    private Integer audienceAge = 13;
    private String score = "1";
    private String org;
    private String country = "ایران";
    private Integer duration = 0;
    private Integer views = 0;
    private String poster;
    private String posterMobile;
    private String trailer;
    private LocalDateTime broadcastDate;


    // Relations: send IDs for related entities.
    private List<Long> actorIds;
    private List<Long> categoryIds;
    private List<Long> directorIds;
    private List<Long> hostIds;
    private List<Long> producerIds;
    private List<Long> writerIds;

    // Many-to-One relationships: send a single ID for each.
    @NotNull
    private Long typeId;
    private Long serialQuizId;
    private Long singleQuizId;

}
