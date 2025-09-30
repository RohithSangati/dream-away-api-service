package com.dreamaway.api.dto.Response;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PendingPropertiesListResponseDto {

    private List<PendingPropertyRecordResponseDto>  properties;

    private Long totalPendingProperties;

}
