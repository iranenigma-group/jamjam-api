package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PictureAdCreateDto {
    @NotBlank
    private String title;

    @NotBlank
    private String timestampInput;
    private String timestampSeconds;

// Omit timestampSeconds since this may be computed from timestampInput

    @NotBlank
    private String ads;

//    @NotBlank
//    private String imageUrl;

    @NotNull
    private Integer hold;  // Typically provided as 4 by default

    @NotNull
    private Long objectId;

}
