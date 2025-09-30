package com.dreamaway.api.mapper;

import com.dreamaway.api.dto.Request.GetInTouchRequestDto;
import com.dreamaway.api.entity.GetInTouch;
import org.springframework.stereotype.Component;

@Component
public class GetInTouchMapper {

    public GetInTouch toEntity(GetInTouchRequestDto getInTouchRequestDto) {
        GetInTouch getInTouch = new GetInTouch();
        return GetInTouch.builder()
                .firstName(getInTouchRequestDto.getFirstName())
                .lastName(getInTouchRequestDto.getLastName())
                .email(getInTouchRequestDto.getEmail())
                .subject(getInTouchRequestDto.getSubject())
                .message(getInTouchRequestDto.getMessage())
                .build();
    }

}
