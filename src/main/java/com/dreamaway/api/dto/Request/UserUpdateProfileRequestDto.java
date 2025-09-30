package com.dreamaway.api.dto.Request;

import com.dreamaway.api.annotation.ValidDateFormat;
import com.dreamaway.api.annotation.ValidPhoneNumber;
import com.dreamaway.api.enums.Gender;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@ValidPhoneNumber(
        countryCodeField = "countryCode",
        phoneNumberField = "mobileNumber"
)
@ValidPhoneNumber(
        countryCodeField = "emergencyContactCountryCode",
        phoneNumberField = "emergencyContactNumber"
)
public class UserUpdateProfileRequestDto {

    @NotBlank(message = "First name should not be blank")
    private String firstName;

    @NotBlank(message = "Last name should not be blank")
    private String lastName;

    @NotBlank(message = "Email should not be blank")
    @Email(message = "Email should be valid")
    private String userName;

    @ValidDateFormat
    private String dateOfBirth;

    @Size(max = 200,message = "Bio should not exceed 200 characters")
    private String bio;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Email(message = "Secondary Email should be valid")
    private String secondaryEmail;

    private String countryCode;

    private String mobileNumber;

    private String emergencyContactCountryCode;

    private String emergencyContactNumber;

    private String country;

    private String state;

    private String city;

    @Pattern(
            regexp = "^$|^[0-9]{5,6}$",
            message = "Postal code should be exactly 5 or 6 digits"
    )
    private String postalCode;

    @Size(max = 100, message = "Address1 should not exceed 100 characters")
    private String address1;


    @Size(max = 100, message = "Address2 should not exceed 100 characters")
    private String address2;

}
