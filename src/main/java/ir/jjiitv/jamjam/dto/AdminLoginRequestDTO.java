package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AdminLoginRequestDTO {
    @NotNull(message = "ایمیل الزامی است")
    private String email;

    @NotNull(message = "رمزعبور الزامی است")
    private String password;
}