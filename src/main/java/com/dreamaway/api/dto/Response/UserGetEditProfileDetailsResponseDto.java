package com.dreamaway.api.dto.Response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserGetEditProfileDetailsResponseDto {

    private String firstName;
    private String lastName;
    private String userName;
    private String dateOfBirth;
    private String bio;
    private String gender;
    private String secondaryEmail;
    private String countryCode;
    private String mobileNumber;
    private String emergencyContactCountryCode;
    private String emergencyContactNumber;
    private String country;
    private String state;
    private String city;
    private String postalCode;
    private String address1;
    private String address2;

}
