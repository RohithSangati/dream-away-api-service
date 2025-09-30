package com.dreamaway.api.controller;

import com.dreamaway.api.enums.ApiResponseCustomCode;
import com.dreamaway.api.service.interfaces.IReferenceDataService;
import com.dreamaway.api.utils.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/reference-data")
public class ReferenceDataController {

    private final IReferenceDataService referenceDataService;

    public ReferenceDataController(IReferenceDataService referenceDataService) {
        this.referenceDataService = referenceDataService;
    }

    @GetMapping("/countries")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> getCountries() {
        List<Map<String, Object>> countries = referenceDataService.getCountries();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully loaded countries", ApiResponseCustomCode.SUCCESS, countries));
    }

}
