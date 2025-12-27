package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ImageCreateDto {
    @NotBlank(message = "Image file path must not be blank")
    private String image;

    @NotNull(message = "LiveIndex id must not be null")
    private Long liveId;
}
