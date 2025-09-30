package com.dreamaway.api.dto.Response;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class UserLoginResponseDto {
    private String token;
    private Map<String, Object> userDetails;
}
