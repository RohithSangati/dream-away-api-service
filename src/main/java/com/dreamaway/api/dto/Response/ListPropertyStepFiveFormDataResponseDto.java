package com.dreamaway.api.dto.Response;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@Builder
public class ListPropertyStepFiveFormDataResponseDto {

    private List<Map<String,String>> uploadedImages;

}
