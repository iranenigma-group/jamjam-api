package ir.jjiitv.jamjam.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class LoginDTO {

    @NotBlank(message = "فیلد نام کاربری الزامی است")
    private String username;

    @NotBlank(message = "فیلد کلمه عبور الزامی است")
    private String password;
}
