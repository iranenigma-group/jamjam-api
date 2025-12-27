package ir.jjiitv.jamjam.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class AdminObjectResponseDTO {
    private Long id;
    private String title;
    private Video video;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Video {
        private Long id;
        private String title;
    }
}
