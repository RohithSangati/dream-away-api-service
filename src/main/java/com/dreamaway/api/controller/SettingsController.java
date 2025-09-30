package com.dreamaway.api.controller;

import com.dreamaway.api.dto.Request.UpdateNotificationSettingsRequestDto;
import com.dreamaway.api.dto.Request.UserNameRequestDto;
import com.dreamaway.api.dto.Response.GetNotificationSettingsResponseDto;
import com.dreamaway.api.enums.ApiResponseCustomCode;
import com.dreamaway.api.service.interfaces.ISettingsService;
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
@RequestMapping("/settings")
public class SettingsController {

    private final ISettingsService settingsService;

    public SettingsController(ISettingsService settingsService) {
        this.settingsService = settingsService;
    }

    @PostMapping("/updateNotificationSettings")
    public ResponseEntity<ApiResponse<Void>> updateNotificationSettings(@Valid @RequestBody UpdateNotificationSettingsRequestDto updateNotificationSettingsRequestDto) {
        settingsService.updateNotificationSettings(updateNotificationSettingsRequestDto);
        log.info("Successfully updated user notification settings : {}", updateNotificationSettingsRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("User settings updated successfully", ApiResponseCustomCode.SUCCESS, null));
    }

    @PostMapping("/getNotificationSettings")
    public ResponseEntity<ApiResponse<GetNotificationSettingsResponseDto>> getNotificationSettings(@Valid @RequestBody UserNameRequestDto userNameRequestDto) {
        GetNotificationSettingsResponseDto getNotificationSettingsResponseDto = settingsService.getNotificationSetting(userNameRequestDto);
        log.info("Successfully fetched user notification settings : {}", userNameRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully fetched user notification settings", ApiResponseCustomCode.SUCCESS, getNotificationSettingsResponseDto));
    }

}
