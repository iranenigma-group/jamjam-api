package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.Email;
import lombok.Data;

@Data

public class UserUpdateDto {
    private String username;

    private String password;

    @Email
    private String email;

    private String firstName;

    private String lastName;
}
