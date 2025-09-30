package com.dreamaway.api.dto.Response;

import com.dreamaway.api.enums.CancellationPolicy;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@Builder
public class ViewPropertyResponseDto {

    private String propertyType;

    private String name;

    private String rating;

    private String mobileNumber;

    private String city;

    private String postalCode;

    private String address;

    private ListPropertyStepThreeFormDataResponseDto amenities;

    Map<String, ListPropertyStepFourFormDataResponseDto> roomData;

    private List<Map<String,String>> uploadedImages;

    private Integer checkInTime;

    private Integer checkOutTime;

    private CancellationPolicy cancellationPolicy;

    private Map<String,String> policyDocumentObject;

    private String accountNumber;

    private String confirmAccountNumber;

    private String ifscCode;

    private String bankName;

}
