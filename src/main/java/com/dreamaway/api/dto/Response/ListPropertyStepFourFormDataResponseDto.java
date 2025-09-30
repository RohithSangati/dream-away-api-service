package com.dreamaway.api.dto.Response;

import com.dreamaway.api.enums.BedType;
import com.dreamaway.api.enums.RoomType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@Builder
public class ListPropertyStepFourFormDataResponseDto {

    private String name;

    private Integer count;

    @Enumerated(EnumType.STRING)
    private RoomType roomType;

    @Enumerated(EnumType.STRING)
    private BedType bedType;

    private String description;

    private Boolean isExtraBedProviding;

    private Integer maximumAdults;

    private Integer maximumChildren;

    private Integer maximumOccupancy;

    private Long price;

    private List<Map<String,String>> uploadedImages;

}
