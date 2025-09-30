package com.dreamaway.api.dto.Request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ApproveOrRejectPropertyRequestDto {

    private Long hotelId;

    private Boolean approved;

}
