package com.dreamaway.api.dto.Response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserSignUpResponseDto {
    private Long id;
    private String userName;
}
