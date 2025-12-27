package ir.jjiitv.jamjam.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Data
public class AdminSubtitleResponseDTO {
    private Long id;
    private String language;
    private String file;
    private String fileUrl;

    private AdminObjectResponseDTO object;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
