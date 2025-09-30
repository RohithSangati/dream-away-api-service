package com.dreamaway.api.dto.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VerifyPasswordOtpRequestDto {

    @Min(value = 100000,message = "Otp should be a six digit number")
    @Max(value = 999999,message = "Otp should be a six digit number")
    private Integer otp;

    @NotBlank(message = "Email should not be blank")
    @Email(message = "Email should be valid")
    private String userName;

}
