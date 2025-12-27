package ir.jjiitv.jamjam.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;

import lombok.Data;

@Data
public class ContactDTO {

    @NotBlank(message = "نام الزامی است")
    private String name;

    @NotBlank(message = "ایمیل الزامی است")
    @Email(message = "فرمت ایمیل نادرست است")
    private String email;

    @NotBlank(message = "شماره تلفن الزامی است")
    private String phone;

    @NotBlank(message = "متن پیام الزامی است")
    private String message;

}
