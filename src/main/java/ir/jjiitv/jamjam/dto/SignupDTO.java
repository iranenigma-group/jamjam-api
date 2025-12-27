package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SignupDTO {

    @NotBlank(message = "نام کاربری الزامی است")
    private String username;

    @NotBlank(message = "رمز عبور الزامی است")
    private String password;

    @NotBlank(message = "ایمیل الزامی است")
    @Email(message = "فرمت ایمیل معتبر نیست")
    private String email;

//    @NotBlank(message = "نام الزامی است")
//    private String firstName;
//
//    @NotBlank(message = "نام خانوادگی الزامی است")
//    private String lastName;
}
