package com.dreamaway.api.dto.Response;

import com.dreamaway.api.enums.HotelStarRating;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ListPropertyStepTwoFormDataResponseDto {

    private String name;

    private HotelStarRating rating;

    private String countryCode;

    private String mobileNumber;

    private String city;

    private String postalCode;

    private String address;

}
