package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SliderCreateDto {
    @NotBlank
    private String title;
    @NotBlank
    private String poster;

//    @NotBlank
    private String summary;

    private String score = "1";

    @NotBlank
    private String video; // video file path

    private Integer order = 0;

    @NotNull
    private Long linkId; // the id of the related Video (for the link)

}
