package ir.jjiitv.jamjam.dto;
import java.time.LocalDateTime;


import lombok.Data;

@Data
public class UpdateWatchTimeDto {
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
