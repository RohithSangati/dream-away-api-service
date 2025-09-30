package com.dreamaway.api.dto.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GetInTouchRequestDto {

    @NotBlank(message = "First name should not be blank")
    @Size(min = 1, max = 100, message = "First name should not exceed more than 100 characters")
    private String firstName;

    @NotBlank(message = "Last name should not be blank")
    @Size(min = 1, max = 100, message = "Last name should not exceed more than 100 characters")
    private String lastName;

    @NotBlank(message = "Email should not be blank")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Subject should not be blank")
    @Size(min = 1, max = 100, message = "Message should not exceed more than 100 characters")
    private String subject;

    @NotBlank(message = "Message should not be blank")
    @Size(min = 1, max = 500, message = "Message should not exceed more than 500 characters")
    private String message;


}
