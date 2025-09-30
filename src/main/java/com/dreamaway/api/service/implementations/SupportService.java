package com.dreamaway.api.service.implementations;

import com.dreamaway.api.dto.Request.GetInTouchRequestDto;
import com.dreamaway.api.entity.GetInTouch;
import com.dreamaway.api.mapper.GetInTouchMapper;
import com.dreamaway.api.repository.GetInTouchRepository;
import com.dreamaway.api.service.interfaces.ISupportService;
import org.springframework.stereotype.Service;

@Service
public class SupportService implements ISupportService {

    private final GetInTouchRepository getInTouchRepository;
    private final GetInTouchMapper getInTouchMapper;

    public SupportService(GetInTouchRepository getInTouchRepository, GetInTouchMapper getInTouchMapper) {
        this.getInTouchRepository = getInTouchRepository;
        this.getInTouchMapper = getInTouchMapper;
    }


    @Override
    public void contact(GetInTouchRequestDto getInTouchRequestDto) {
        GetInTouch getInTouch = getInTouchMapper.toEntity(getInTouchRequestDto);
        if (getInTouch == null) {
            throw new RuntimeException("Some thing went wrong!");
        }
        getInTouchRepository.save(getInTouch);
    }
}
