package com.dreamaway.api.service.interfaces;

import com.dreamaway.api.dto.Request.ApproveOrRejectPropertyRequestDto;
import com.dreamaway.api.dto.Request.HotelIdRequestDto;
import com.dreamaway.api.dto.Request.PaginationRequestDto;
import com.dreamaway.api.dto.Response.PendingPropertiesListResponseDto;
import com.dreamaway.api.dto.Response.ViewPropertyResponseDto;

public interface IAdminService {

    public PendingPropertiesListResponseDto getPendingPropertyRequests(PaginationRequestDto paginationRequestDto);

    public void approveOrRejectRequest(ApproveOrRejectPropertyRequestDto approveOrRejectPropertyRequestDto);

    public ViewPropertyResponseDto fetchViewPropertyDetails(HotelIdRequestDto hotelIdRequestDto);
}
