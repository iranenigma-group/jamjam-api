package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LiveIndexCreateDto {
    @NotBlank
    private String title;

    private String poster;

    private String posterMobile;

    @NotNull
    private LocalDateTime timer;

    private boolean repeatable = false;

    private String link;

    @NotNull
    private int liveTime;

    private String daysOfWeek = "";

    @NotNull
    private Long videoId;  // This will be used to load the related Video entity for the "notLive" field.

}
