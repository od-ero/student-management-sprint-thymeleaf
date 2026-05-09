package net.javaguides.sms.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private Long id;
    @NotEmpty(message = "Name Is Required")
    private String name;
    @NotEmpty(message = "Email Is Required")
    @Email

    private String email;

    @NotEmpty(message = "Role Is Required")
    private String role;

    @NotEmpty(message = "Password Is Required")
    private String password;
}
