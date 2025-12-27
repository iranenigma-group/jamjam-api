package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MidrollCreateDto {
    @NotBlank
    private String title;

    @NotBlank
    private String timestampInput;

    private String timestampSeconds;

// We let the system handle timestampSeconds (for example, via conversion logic) so it’s excluded from the DTO

    @NotBlank
    private String ads;

    @NotNull
    private Long objectId;

}
