package com.dreamaway.api.dto.Request;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class HotelIdRequestDto {

    @NotNull(message = "Hotel Id should not be blank")
    private Long hotelId;

}
