package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdminCreateDto {

    @NotBlank(message = "ایمیل اجباری است")
    @Email(message = "ایمیل وارد شده نامعتبر است")
    private String email;

    @NotBlank(message = "رمزعبور الزامی است")
    private String password;

    private String firstName;
    private String lastName;
}
