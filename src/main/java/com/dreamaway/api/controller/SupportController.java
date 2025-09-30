package com.dreamaway.api.controller;

import com.dreamaway.api.dto.Request.GetInTouchRequestDto;
import com.dreamaway.api.enums.ApiResponseCustomCode;
import com.dreamaway.api.service.interfaces.ISupportService;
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
@RequestMapping("/support")
public class SupportController {

    private final ISupportService supportService;

    public SupportController(ISupportService supportService) {
        this.supportService = supportService;
    }

    @PostMapping("/contact")
    public ResponseEntity<ApiResponse<Void>> contact(@Valid @RequestBody GetInTouchRequestDto getInTouchRequestDto) {
        supportService.contact(getInTouchRequestDto);
        log.info("Successfully submitted contact request");
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Your request has been submitted successfully. Our team will reach out to you shortly.", ApiResponseCustomCode.CREATED, null));
    }

}
