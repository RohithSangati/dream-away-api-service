package com.dreamaway.api.dto.Response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PendingPropertyRecordResponseDto {

    private Long hotelId;

    private String name;

    private String propertyType;

    private Integer noOfRooms;

    private String rating;

}
