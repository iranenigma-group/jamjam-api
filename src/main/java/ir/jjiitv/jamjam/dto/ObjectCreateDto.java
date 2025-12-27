package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ObjectCreateDto {
    @NotBlank
    private String title;

    private String videoObject;

    private String description;

    private LocalDateTime broadcastDate;

    private String poster;

    private int count = 0;

    @NotNull
    private Long videoId;

    private Long seasonId;
}