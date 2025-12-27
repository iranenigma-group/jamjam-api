package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AdCreateDto {

    @NotBlank
    private String adEnd;

    @NotBlank
    private String adStart;

    // Optional: if you want to allow count to be provided on create; otherwise, count may default to 0.
    private int count = 0;

    @NotNull
    private Long objectId;

}
