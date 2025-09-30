package com.dreamaway.api.controller;

import com.dreamaway.api.dto.Request.ApproveOrRejectPropertyRequestDto;
import com.dreamaway.api.dto.Request.HotelIdRequestDto;
import com.dreamaway.api.dto.Request.PaginationRequestDto;
import com.dreamaway.api.dto.Response.PendingPropertiesListResponseDto;
import com.dreamaway.api.dto.Response.ViewPropertyResponseDto;
import com.dreamaway.api.enums.ApiResponseCustomCode;
import com.dreamaway.api.service.interfaces.IAdminService;
import com.dreamaway.api.utils.ApiResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/admin")
public class AdminController {

    private final IAdminService adminService;

    public AdminController(IAdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/getPendingPropertyRequests")
    public ResponseEntity<ApiResponse<PendingPropertiesListResponseDto>> getPendingPropertyRequests(@Valid @RequestBody PaginationRequestDto paginationRequestDto) {
        PendingPropertiesListResponseDto pendingPropertiesListResponseDto = adminService.getPendingPropertyRequests(paginationRequestDto);
        log.info("Successfully fetched pending property requests");
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully fetched property requests", ApiResponseCustomCode.SUCCESS, pendingPropertiesListResponseDto));
    }

    @PostMapping("/approveOrRejectRequest")
    public ResponseEntity<ApiResponse<Void>> approveOrRejectRequest(@Valid @RequestBody ApproveOrRejectPropertyRequestDto approveOrRejectPropertyRequestDto) {
        adminService.approveOrRejectRequest(approveOrRejectPropertyRequestDto);
        log.info("Successfully approved or rejected requests");
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully " + (approveOrRejectPropertyRequestDto.getApproved() ? "Approved!" : "Rejected!"), ApiResponseCustomCode.SUCCESS, null));
    }

    @PostMapping("/fetchViewPropertyDetails")
    public ResponseEntity<ApiResponse<ViewPropertyResponseDto>> fetchViewPropertyDetails(@Valid @RequestBody HotelIdRequestDto hotelIdRequestDto) {
        ViewPropertyResponseDto viewProperty = adminService.fetchViewPropertyDetails(hotelIdRequestDto);
        log.info("Successfully fetched Property details");
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully fetched property details", ApiResponseCustomCode.SUCCESS, viewProperty));
    }

}
