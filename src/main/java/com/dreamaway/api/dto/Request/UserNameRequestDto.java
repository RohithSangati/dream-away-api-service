package com.dreamaway.api.dto.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserNameRequestDto {

    @NotBlank(message = "Email should not be blank")
    @Email(message = "Email should be valid")
    private String userName;

}
