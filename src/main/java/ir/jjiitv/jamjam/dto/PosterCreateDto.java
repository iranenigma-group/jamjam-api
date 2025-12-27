package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PosterCreateDto {

    @NotBlank(message = "File URL must not be blank")
    private String fileUrl;

    // Optionally, you can allow the client to specify if the poster should be active.
    // The service will handle deactivating other posters if this is true.
    private Boolean active = true;
}
