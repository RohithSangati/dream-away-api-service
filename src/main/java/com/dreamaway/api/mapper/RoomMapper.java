package com.dreamaway.api.mapper;

import com.dreamaway.api.dto.Request.RoomRequestDto;
import com.dreamaway.api.entity.File;
import com.dreamaway.api.entity.Room;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RoomMapper {

    public Room toEntity(RoomRequestDto roomRequestDto, List<File> images) {
        return Room.builder()
                .name(roomRequestDto.getName())
                .count(roomRequestDto.getCount())
                .roomType(roomRequestDto.getRoomType())
                .bedType(roomRequestDto.getBedType())
                .description(roomRequestDto.getDescription())
                .isExtraBedProviding(roomRequestDto.getIsExtraBedProviding())
                .maximumAdults(roomRequestDto.getMaximumAdults())
                .maximumChildren(roomRequestDto.getMaximumChildren())
                .maximumOccupancy(roomRequestDto.getMaximumOccupancy())
                .price(roomRequestDto.getPrice())
                .images(images)
                .build();
    }

}
