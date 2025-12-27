package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SocialCreateDTO {
    @NotBlank(message = "نام الزامی است")
    private String name;

    @NotBlank(message = "ایمیل یا لینک الزامی است")
    private String link;

    // You can add further validations if needed (e.g., URL format)
    private String picture;
}
