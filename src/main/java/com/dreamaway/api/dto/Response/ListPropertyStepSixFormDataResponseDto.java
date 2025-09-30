package com.dreamaway.api.dto.Response;

import com.dreamaway.api.enums.CancellationPolicy;
import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class ListPropertyStepSixFormDataResponseDto {

    private Integer checkInTime;

    private Integer checkOutTime;

    private CancellationPolicy cancellationPolicy;

    private Map<String,String> policyDocumentObject;

}
