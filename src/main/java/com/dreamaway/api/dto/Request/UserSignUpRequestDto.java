package com.dreamaway.api.dto.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserSignUpRequestDto {

    @NotBlank(message = "Email should not be blank")
    @Email(message = "Email should be valid")
    private String userName;

    @NotBlank(message = "Password should not be blank")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z0-9]).{8,}$",
            message = "Password must be at least 8 characters long and contains at least one number, uppercase, lowercase, and special character"
    )
    private String password;

    @NotBlank(message = "First name should not be blank")
    private String firstName;

    @NotBlank(message = "Last name should not be blank")
    private String lastName;

}