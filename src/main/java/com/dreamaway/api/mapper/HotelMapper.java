package com.dreamaway.api.mapper;

import com.dreamaway.api.dto.Request.ListPropertyStepRequestDto;
import com.dreamaway.api.dto.Response.*;
import com.dreamaway.api.entity.Amenities;
import com.dreamaway.api.entity.File;
import com.dreamaway.api.entity.Hotel;
import com.dreamaway.api.entity.User;
import com.dreamaway.api.enums.HotelStatus;
import com.dreamaway.api.enums.HotelStep;
import com.dreamaway.api.service.interfaces.IFileUploadService;
import com.dreamaway.api.utils.AppUtil;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class HotelMapper {

    public Hotel toEntity(ListPropertyStepRequestDto listPropertyStepRequestDto, User owner) {
        return Hotel.builder()
                .propertyType(listPropertyStepRequestDto.getPropertyType())
                .owner(owner)
                .status(HotelStatus.DRAFT)
                .step(HotelStep.STEP_1)
                .build();
    }

    public List<FetchPropertyInfoResponseDto> toFetchPropertyDraftsResponseDto(List<Hotel> hotels) {
        if (hotels == null) return null;
        return hotels.stream()
                .map(hotel -> FetchPropertyInfoResponseDto.builder()
                        .id(hotel.getId())
                        .name(hotel.getName())
                        .lastSaved(Instant.ofEpochMilli(hotel.getUpdatedOn()))
                        .build())
                .collect(Collectors.toList());
    }

    public ListPropertyStepOneFormDataResponseDto toListPropertyStepOneFormDataDto(Hotel hotel) {
        if (hotel == null) return null;
        return ListPropertyStepOneFormDataResponseDto.builder()
                .propertyType(hotel.getPropertyType().toString())
                .build();
    }

    public ListPropertyStepTwoFormDataResponseDto toListPropertyStepTwoFormDataDto(Hotel hotel) {
        if (hotel == null) return null;
        return ListPropertyStepTwoFormDataResponseDto.builder()
                .name(hotel.getName())
                .rating(hotel.getRating())
                .countryCode(hotel.getCountryCode())
                .mobileNumber(hotel.getMobileNumber())
                .city(hotel.getCity())
                .postalCode(hotel.getPostalCode())
                .address(hotel.getAddress())
                .build();
    }

    public ListPropertyStepThreeFormDataResponseDto toListPropertyStepThreeFormDataDto(Hotel hotel) {
        if (hotel == null) return null;
        Amenities amenities = hotel.getAmenities();
        return ListPropertyStepThreeFormDataResponseDto.builder()
                .airConditioning(amenities.getAirConditioning())
                .elevator(amenities.getElevator())
                .dailyHousekeeping(amenities.getDailyHousekeeping())
                .parking(amenities.getParking())
                .powerBackup(amenities.getPowerBackup())
                .freeWifi(amenities.getFreeWifi())
                .smokingRooms(amenities.getSmokingRooms())
                .roomService(amenities.getRoomService())
                .laundryService(amenities.getLaundryService())
                .wakeUpCall(amenities.getWakeUpCall())
                .swimmingPool(amenities.getSwimmingPool())
                .spa(amenities.getSpa())
                .wellnessCenter(amenities.getWellnessCenter())
                .gym(amenities.getGym())
                .yogaRoom(amenities.getYogaRoom())
                .meditationRoom(amenities.getMeditationRoom())
                .salon(amenities.getSalon())
                .steamRoom(amenities.getSteamRoom())
                .hairDryer(amenities.getHairDryer())
                .fireplace(amenities.getFireplace())
                .iron(amenities.getIron())
                .miniFridge(amenities.getMiniFridge())
                .geyserWaterHeater(amenities.getGeyserWaterHeater())
                .television(amenities.getTelevision())
                .wardrobeCloset(amenities.getWardrobeCloset())
                .locker(amenities.getLocker())
                .workspace(amenities.getWorkspace())
                .restaurant(amenities.getRestaurant())
                .diningArea(amenities.getDiningArea())
                .coffeeShop(amenities.getCoffeeShop())
                .vegetarianCuisine(amenities.getVegetarianCuisine())
                .cafeLounge(amenities.getCafeLounge())
                .bar(amenities.getBar())
                .inRoomDining(amenities.getInRoomDining())
                .buffetService(amenities.getBuffetService())
                .bbqFacilities(amenities.getBbqFacilities())
                .cctvSurveillance(amenities.getCctvSurveillance())
                .fireExtinguishers(amenities.getFireExtinguishers())
                .smokeDetectors(amenities.getSmokeDetectors())
                .securityAlarms(amenities.getSecurityAlarms())
                .securityGuard(amenities.getSecurityGuard())
                .doctorOnCall(amenities.getDoctorOnCall())
                .emergencyExits(amenities.getEmergencyExits())
                .keyCardAccess(amenities.getKeyCardAccess())
                .reception(amenities.getReception())
                .lawnGarden(amenities.getLawnGarden())
                .lobbySeatingArea(amenities.getLobbySeatingArea())
                .terraceRooftopAccess(amenities.getTerraceRooftopAccess())
                .waitingArea(amenities.getWaitingArea())
                .kidsPlayArea(amenities.getKidsPlayArea())
                .library(amenities.getLibrary())
                .gameRoom(amenities.getGameRoom())
                .build();
    }

    public Map<String, ListPropertyStepFourFormDataResponseDto> toListPropertyStepFourFormDataDto(Hotel hotel, IFileUploadService fileUploadService) {
        Map<String, ListPropertyStepFourFormDataResponseDto> listPropertyStepFourFormDataResponseDtoMap = new HashMap<>();
        hotel.getRooms()
                .forEach(
                        room -> {
                            List<Map<String, String>> uploadedImages = getFileUrlObjectsFromFile(fileUploadService, room.getImages());
                            listPropertyStepFourFormDataResponseDtoMap.put(room.getRoomType().toString(), ListPropertyStepFourFormDataResponseDto.builder()
                                    .name(room.getName())
                                    .count(room.getCount())
                                    .roomType(room.getRoomType())
                                    .bedType(room.getBedType())
                                    .description(room.getDescription())
                                    .maximumAdults(room.getMaximumAdults())
                                    .maximumChildren(room.getMaximumChildren())
                                    .maximumOccupancy(room.getMaximumOccupancy())
                                    .isExtraBedProviding(room.getIsExtraBedProviding())
                                    .price(room.getPrice())
                                    .uploadedImages(uploadedImages)
                                    .build());
                        }
                );
        return listPropertyStepFourFormDataResponseDtoMap;
    }

    public ListPropertyStepFiveFormDataResponseDto toListPropertyStepFiveFormDataDto(Hotel hotel, IFileUploadService fileUploadService) {
        List<Map<String, String>> uploadedImages = getFileUrlObjectsFromFile(fileUploadService, hotel.getImages());
        return ListPropertyStepFiveFormDataResponseDto.builder()
                .uploadedImages(uploadedImages)
                .build();
    }

    private List<Map<String, String>> getFileUrlObjectsFromFile(IFileUploadService fileUploadService, List<File> images) {
        List<Map<String, String>> uploadedImages = new ArrayList<>();
        images.forEach(image -> {
            String fileName = image.getFileName();
            String fileUrl = fileUploadService.getFileUrl(image.getFileKey());
            Map<String, String> map = new HashMap<>();
            map.put("fileName", fileName);
            map.put("fileUrl", fileUrl);
            map.put("type", image.getFileType());
            uploadedImages.add(map);
        });
        return uploadedImages;
    }

    public ListPropertyStepSixFormDataResponseDto toListPropertyStepSixFormDataDto(Hotel hotel, IFileUploadService fileUploadService) {
        File policyDocument = hotel.getPolicyDocument();
        String fileUrl = AppUtil.getDownloadPathByKey(policyDocument.getFileKey());
        Map<String, String> policyDocumentMap = new HashMap<>();
        policyDocumentMap.put("fileName", policyDocument.getFileName());
        policyDocumentMap.put("fileUrl", fileUrl);
        return ListPropertyStepSixFormDataResponseDto.builder()
                .checkInTime(hotel.getCheckInTime())
                .checkOutTime(hotel.getCheckOutTime())
                .cancellationPolicy(hotel.getCancellationPolicy())
                .policyDocumentObject(policyDocumentMap)
                .build();
    }

    public ListPropertyStepSevenFormDataResponseDto toListPropertyStepSevenFormDataDto(Hotel hotel) {
        return ListPropertyStepSevenFormDataResponseDto.builder()
                .accountNumber(hotel.getAccountNumber())
                .confirmAccountNumber(hotel.getAccountNumber())
                .ifscCode(hotel.getIfscCode())
                .bankName(hotel.getBankName())
                .build();
    }

    public DraftAndPendingPropertiesCountResponseDto toDraftAndPendingPropertiesCountResponseDto(Long draftsCount, Long pendingCount) {
        return DraftAndPendingPropertiesCountResponseDto.builder()
                .drafts(draftsCount)
                .pendingApproval(pendingCount)
                .build();
    }

    public PendingPropertiesListResponseDto toPendingPropertiesListResponseDto(List<PendingPropertyRecordResponseDto> pendingPropertyRecordResponseDtos, Long totalCount) {
        return PendingPropertiesListResponseDto.builder()
                .properties(pendingPropertyRecordResponseDtos)
                .totalPendingProperties(totalCount)
                .build();
    }

    public ViewPropertyResponseDto toViewPropertyResponseDto(Hotel hotel,IFileUploadService fileUploadService) {
        ListPropertyStepThreeFormDataResponseDto amenities = this.toListPropertyStepThreeFormDataDto(hotel);
        List<Map<String, String>> uploadedImages = getFileUrlObjectsFromFile(fileUploadService, hotel.getImages());
        File policyDocument = hotel.getPolicyDocument();
        String fileUrl = AppUtil.getDownloadPathByKey(policyDocument.getFileKey());
        Map<String, String> policyDocumentMap = new HashMap<>();
        policyDocumentMap.put("fileName", policyDocument.getFileName());
        policyDocumentMap.put("fileUrl", fileUrl);
        Map<String, ListPropertyStepFourFormDataResponseDto> roomData = this.toListPropertyStepFourFormDataDto(hotel, fileUploadService);
        return ViewPropertyResponseDto.builder()
                .propertyType(hotel.getPropertyType().toString())
                .name(hotel.getName())
                .rating(hotel.getRating().toString())
                .mobileNumber((hotel.getCountryCode() + " - " + hotel.getMobileNumber()))
                .city(hotel.getCity())
                .postalCode(hotel.getPostalCode())
                .address(hotel.getAddress())
                .amenities(amenities)
                .uploadedImages(uploadedImages)
                .checkInTime(hotel.getCheckInTime())
                .checkOutTime(hotel.getCheckOutTime())
                .cancellationPolicy(hotel.getCancellationPolicy())
                .policyDocumentObject(policyDocumentMap)
                .accountNumber(hotel.getAccountNumber())
                .ifscCode(hotel.getIfscCode())
                .bankName(hotel.getBankName())
                .roomData(roomData)
                .build();
    }
}
