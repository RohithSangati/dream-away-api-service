package com.dreamaway.api.controller;

import com.dreamaway.api.dto.Request.HotelIdRequestDto;
import com.dreamaway.api.dto.Request.ListPropertyStepRequestDto;
import com.dreamaway.api.dto.Request.UserNameRequestDto;
import com.dreamaway.api.dto.Response.*;
import com.dreamaway.api.enums.ApiResponseCustomCode;
import com.dreamaway.api.exception.BindingResultException;
import com.dreamaway.api.service.interfaces.IHotelService;
import com.dreamaway.api.utils.ApiResponse;
import com.dreamaway.api.validator.groups.*;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/hotel")
public class HotelController {

    private final IHotelService hotelService;

    public HotelController(IHotelService hotelService) {
        this.hotelService = hotelService;
    }

    @PostMapping("/fetchPropertyDrafts")
    public ResponseEntity<ApiResponse<List<FetchPropertyInfoResponseDto>>> fetchPropertyDrafts(@Valid @RequestBody UserNameRequestDto userNameRequestDto) {
        List<FetchPropertyInfoResponseDto> fetchPropertyInfoResponseDtoList = hotelService.fetchPropertyDrafts(userNameRequestDto);
        log.info("Successfully fetched property drafts for the user : {}", userNameRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully fetched property drafts", ApiResponseCustomCode.SUCCESS, fetchPropertyInfoResponseDtoList));
    }

    @PostMapping("/deleteDraft")
    public ResponseEntity<ApiResponse<Void>> deleteDraft(@Valid @RequestBody HotelIdRequestDto hotelIdRequestDto) {
        hotelService.deleteDraft(hotelIdRequestDto);
        log.info("Successfully deleted draft - {}", hotelIdRequestDto.getHotelId());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Draft has been successfully deleted!", ApiResponseCustomCode.SUCCESS, null));
    }

    @PostMapping("/fetchPendingProperties")
    public ResponseEntity<ApiResponse<List<FetchPropertyInfoResponseDto>>> fetchPendingProperties(@Valid @RequestBody UserNameRequestDto userNameRequestDto) {
        List<FetchPropertyInfoResponseDto> fetchPropertyInfoResponseDtoList = hotelService.fetchPendingProperties(userNameRequestDto);
        log.info("Successfully fetched pending properties for the user : {}", userNameRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully fetched pending property drafts", ApiResponseCustomCode.SUCCESS, fetchPropertyInfoResponseDtoList));
    }

    @PostMapping("/fetchDraftAndPendingPropertiesCount")
    public ResponseEntity<ApiResponse<DraftAndPendingPropertiesCountResponseDto>> fetchDraftAndPendingPropertiesCount(@Valid @RequestBody UserNameRequestDto userNameRequestDto) {
        DraftAndPendingPropertiesCountResponseDto draftAndPendingPropertiesCountResponseDto = hotelService.fetchDraftAndPendingPropertiesCount(userNameRequestDto);
        log.info("Successfully fetched draft and pending properties count for the user : {}", userNameRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully fetched draft and pending properties count", ApiResponseCustomCode.SUCCESS, draftAndPendingPropertiesCountResponseDto));
    }

    @PostMapping("/deletePendingProperty")
    public ResponseEntity<ApiResponse<Void>> deletePendingProperty(@Valid @RequestBody HotelIdRequestDto hotelIdRequestDto) {
        hotelService.deletePendingProperty(hotelIdRequestDto);
        log.info("Successfully deleted pending property - {}", hotelIdRequestDto.getHotelId());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Pending property has been successfully deleted!", ApiResponseCustomCode.SUCCESS, null));
    }

    @PostMapping("/fetchHotelStepNumber")
    public ResponseEntity<ApiResponse<String>> fetchHotelStepNumber(@Valid @RequestBody HotelIdRequestDto hotelIdRequestDto) {
        String stepNumber = hotelService.fetchHotelStepNumber(hotelIdRequestDto);
        log.info("Successfully fetched draft number - {}", hotelIdRequestDto.getHotelId());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully fetched draft number", ApiResponseCustomCode.SUCCESS, stepNumber));
    }

    @PostMapping("/submitListPropertyStepOne")
    public ResponseEntity<ApiResponse<Long>> submitListPropertyStepOne(@Validated(ListPropertyStep1.class) @RequestBody ListPropertyStepRequestDto listPropertyStepRequestDto) {
        Long hotelId = hotelService.submitListPropertyStepOne(listPropertyStepRequestDto);
        log.info("Successfully saved Step 1: {}", listPropertyStepRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully saved Step 1", ApiResponseCustomCode.SUCCESS, hotelId));
    }

    @PostMapping("/getStepOneData")
    public ResponseEntity<ApiResponse<ListPropertyStepOneFormDataResponseDto>> getStepOneData(@Valid @RequestBody HotelIdRequestDto hotelIdRequestDto) {
        ListPropertyStepOneFormDataResponseDto listPropertyStepOneFormDataResponseDto = hotelService.getStepOneData(hotelIdRequestDto);
        log.info("Successfully fetched Step 1 data: {}", hotelIdRequestDto.getHotelId());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully fetched Step 1 data", ApiResponseCustomCode.SUCCESS, listPropertyStepOneFormDataResponseDto));
    }

    @PostMapping("/submitListPropertyStepTwo")
    public ResponseEntity<ApiResponse<Void>> submitListPropertyStepTwo(@Validated(ListPropertyStep2.class) @RequestBody ListPropertyStepRequestDto listPropertyStepRequestDto) {
        hotelService.submitListPropertyStepTwo(listPropertyStepRequestDto);
        log.info("Successfully saved Step 2: {}", listPropertyStepRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully saved Step 2", ApiResponseCustomCode.SUCCESS, null));
    }

    @PostMapping("/getStepTwoData")
    public ResponseEntity<ApiResponse<ListPropertyStepTwoFormDataResponseDto>> getStepTwoData(@Valid @RequestBody HotelIdRequestDto hotelIdRequestDto) {
        ListPropertyStepTwoFormDataResponseDto listPropertyStepTwoFormDataResponseDto = hotelService.getStepTwoData(hotelIdRequestDto);
        log.info("Successfully fetched Step 2 data: {}", hotelIdRequestDto.getHotelId());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully fetched Step 2 data", ApiResponseCustomCode.SUCCESS, listPropertyStepTwoFormDataResponseDto));
    }


    @PostMapping("/submitListPropertyStepThree")
    public ResponseEntity<ApiResponse<Void>> submitListPropertyStepThree(@Validated(ListPropertyStep3.class) @RequestBody ListPropertyStepRequestDto listPropertyStepRequestDto) {
        hotelService.submitListPropertyStepThree(listPropertyStepRequestDto);
        log.info("Successfully saved Step 3: {}", listPropertyStepRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully saved Step 3", ApiResponseCustomCode.SUCCESS, null));
    }

    @PostMapping("/getStepThreeData")
    public ResponseEntity<ApiResponse<ListPropertyStepThreeFormDataResponseDto>> getStepThreeData(@Valid @RequestBody HotelIdRequestDto hotelIdRequestDto) {
        ListPropertyStepThreeFormDataResponseDto listPropertyStepThreeFormDataResponseDto = hotelService.getStepThreeData(hotelIdRequestDto);
        log.info("Successfully fetched Step 3 data: {}", hotelIdRequestDto.getHotelId());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully fetched Step 3 data", ApiResponseCustomCode.SUCCESS, listPropertyStepThreeFormDataResponseDto));
    }

    @PostMapping(value = "/submitListPropertyStepFour", consumes = "multipart/form-data")
    public ResponseEntity<ApiResponse<Void>> submitListPropertyStepFour(@Validated(ListPropertyStep4.class) @ModelAttribute ListPropertyStepRequestDto listPropertyStepRequestDto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            throw new BindingResultException(bindingResult);
        }
        hotelService.submitListPropertyStepFour(listPropertyStepRequestDto);
        log.info("Successfully saved Step 4 data: {}", listPropertyStepRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully saved Step 4", ApiResponseCustomCode.SUCCESS, null));
    }

    @PostMapping("/getStepFourData")
    public ResponseEntity<ApiResponse<Map<String, ListPropertyStepFourFormDataResponseDto>>> getStepFourData(@Valid @RequestBody HotelIdRequestDto hotelIdRequestDto) {
        Map<String, ListPropertyStepFourFormDataResponseDto> listPropertyStepFourFormDataResponseDtoMap = hotelService.getStepFourData(hotelIdRequestDto);
        log.info("Successfully fetched Step 4 data: {}", hotelIdRequestDto.getHotelId());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully fetched Step 4 data", ApiResponseCustomCode.SUCCESS, listPropertyStepFourFormDataResponseDtoMap));
    }

    @PostMapping(value = "/submitListPropertyStepFive", consumes = "multipart/form-data")
    public ResponseEntity<ApiResponse<Void>> submitListPropertyStepFive(@Validated(ListPropertyStep5.class) @ModelAttribute ListPropertyStepRequestDto listPropertyStepRequestDto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            throw new BindingResultException(bindingResult);
        }
        hotelService.submitListPropertyStepFive(listPropertyStepRequestDto);
        log.info("Successfully saved Step 5 data: {}", listPropertyStepRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully saved Step 5", ApiResponseCustomCode.SUCCESS, null));
    }

    @PostMapping("/getStepFiveData")
    public ResponseEntity<ApiResponse<ListPropertyStepFiveFormDataResponseDto>> getStepFiveData(@Valid @RequestBody HotelIdRequestDto hotelIdRequestDto) {
        ListPropertyStepFiveFormDataResponseDto listPropertyStepFiveFormDataResponseDto = hotelService.getStepFiveData(hotelIdRequestDto);
        log.info("Successfully fetched Step 5 data: {}", hotelIdRequestDto.getHotelId());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully fetched Step 5 data", ApiResponseCustomCode.SUCCESS, listPropertyStepFiveFormDataResponseDto));
    }

    @PostMapping(value = "/submitListPropertyStepSix", consumes = "multipart/form-data")
    public ResponseEntity<ApiResponse<Void>> submitListPropertyStepSix(@Validated(ListPropertyStep6.class) @ModelAttribute ListPropertyStepRequestDto listPropertyStepRequestDto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            throw new BindingResultException(bindingResult);
        }
        hotelService.submitListPropertyStepSix(listPropertyStepRequestDto, true);
        log.info("Successfully saved Step 6 data: {}", listPropertyStepRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully saved Step 6", ApiResponseCustomCode.SUCCESS, null));
    }

    @PostMapping(value = "/submitListPropertyStepSixUpdate")
    public ResponseEntity<ApiResponse<Void>> submitListPropertyStepSixUpdate(@Validated(ListPropertyUpdateStep6.class) @RequestBody ListPropertyStepRequestDto listPropertyStepRequestDto) {
        hotelService.submitListPropertyStepSix(listPropertyStepRequestDto, false);
        log.info("Successfully updated Step 6 data: {}", listPropertyStepRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully saved Step 6", ApiResponseCustomCode.SUCCESS, null));
    }

    @PostMapping("/getStepSixData")
    public ResponseEntity<ApiResponse<ListPropertyStepSixFormDataResponseDto>> getStepSixData(@Valid @RequestBody HotelIdRequestDto hotelIdRequestDto) {
        ListPropertyStepSixFormDataResponseDto listPropertyStepSixFormDataResponseDto = hotelService.getStepSixData(hotelIdRequestDto);
        log.info("Successfully fetched Step 6 data: {}", hotelIdRequestDto.getHotelId());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully fetched Step 6 data", ApiResponseCustomCode.SUCCESS, listPropertyStepSixFormDataResponseDto));
    }

    @PostMapping(value = "/submitListPropertyStepSeven")
    public ResponseEntity<ApiResponse<Void>> submitListPropertyStepSeven(@Validated(ListPropertyStep7.class) @RequestBody ListPropertyStepRequestDto listPropertyStepRequestDto) {
        hotelService.submitListPropertyStepSeven(listPropertyStepRequestDto);
        log.info("Successfully saved Step 7 data: {}", listPropertyStepRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully saved Step 7", ApiResponseCustomCode.SUCCESS, null));
    }

    @PostMapping("/getStepSevenData")
    public ResponseEntity<ApiResponse<ListPropertyStepSevenFormDataResponseDto>> getStepSevenData(@Valid @RequestBody HotelIdRequestDto hotelIdRequestDto) {
        ListPropertyStepSevenFormDataResponseDto listPropertyStepSevenFormDataResponseDto = hotelService.getStepSevenData(hotelIdRequestDto);
        log.info("Successfully fetched Step 7 data: {}", hotelIdRequestDto.getHotelId());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully fetched Step 7 data", ApiResponseCustomCode.SUCCESS, listPropertyStepSevenFormDataResponseDto));
    }


}
