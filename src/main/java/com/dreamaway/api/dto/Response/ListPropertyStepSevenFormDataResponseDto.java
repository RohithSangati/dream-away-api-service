package com.dreamaway.api.dto.Response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ListPropertyStepSevenFormDataResponseDto {

    private String accountNumber;

    private String confirmAccountNumber;

    private String ifscCode;

    private String bankName;

}
