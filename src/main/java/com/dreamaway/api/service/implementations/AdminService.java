package com.dreamaway.api.service.implementations;

import com.dreamaway.api.dto.Request.ApproveOrRejectPropertyRequestDto;
import com.dreamaway.api.dto.Request.HotelIdRequestDto;
import com.dreamaway.api.dto.Request.PaginationRequestDto;
import com.dreamaway.api.dto.Response.PendingPropertiesListResponseDto;
import com.dreamaway.api.dto.Response.PendingPropertyRecordResponseDto;
import com.dreamaway.api.dto.Response.ViewPropertyResponseDto;
import com.dreamaway.api.entity.Hotel;
import com.dreamaway.api.enums.HotelStatus;
import com.dreamaway.api.event.HotelApproveRejectEvent;
import com.dreamaway.api.mapper.HotelMapper;
import com.dreamaway.api.repository.HotelRepository;
import com.dreamaway.api.service.interfaces.IAdminService;
import com.dreamaway.api.service.interfaces.IFileUploadService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService implements IAdminService {

    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;
    private final IFileUploadService fileUploadService;
    private final ApplicationEventPublisher publisher;

    public AdminService(HotelRepository hotelRepository, HotelMapper hotelMapper,IFileUploadService fileUploadService,ApplicationEventPublisher publisher) {
        this.hotelRepository = hotelRepository;
        this.hotelMapper = hotelMapper;
        this.fileUploadService = fileUploadService;
        this.publisher = publisher;
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public PendingPropertiesListResponseDto getPendingPropertyRequests(PaginationRequestDto paginationRequestDto) {
        Pageable pageable = PageRequest.of(paginationRequestDto.getPage() - 1, paginationRequestDto.getPerPage());
        Page<Hotel> hotels = hotelRepository.findAllByStatus(HotelStatus.PENDING, pageable);
        List<PendingPropertyRecordResponseDto> pendingPropertyRecordResponseDtos = hotels.stream()
                .map(hotel -> {
                    return PendingPropertyRecordResponseDto.builder()
                            .hotelId(hotel.getId())
                            .name(hotel.getName())
                            .propertyType(hotel.getPropertyType().toString())
                            .noOfRooms(hotel.getRooms().size())
                            .rating(hotel.getRating().toString())
                            .build();
                })
                .toList();
        Long totalCount = hotelRepository.countByStatus(HotelStatus.PENDING);
        return hotelMapper.toPendingPropertiesListResponseDto(pendingPropertyRecordResponseDtos, totalCount);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public void approveOrRejectRequest(ApproveOrRejectPropertyRequestDto approveOrRejectPropertyRequestDto) {
        Hotel hotel = hotelRepository.findById(approveOrRejectPropertyRequestDto.getHotelId())
                .orElseThrow(() -> new RuntimeException("Hotel not found"));
        hotel.setStatus(approveOrRejectPropertyRequestDto.getApproved() ? HotelStatus.APPROVED : HotelStatus.REJECTED);
        hotelRepository.save(hotel);
        publisher.publishEvent(new HotelApproveRejectEvent(this,hotel));
    }

    @Override
    public ViewPropertyResponseDto fetchViewPropertyDetails(HotelIdRequestDto hotelIdRequestDto) {
        Hotel hotel = hotelRepository.findById(hotelIdRequestDto.getHotelId())
                .orElseThrow(() -> new RuntimeException("Hotel not found"));
        return hotelMapper.toViewPropertyResponseDto(hotel,fileUploadService);
    }
}
