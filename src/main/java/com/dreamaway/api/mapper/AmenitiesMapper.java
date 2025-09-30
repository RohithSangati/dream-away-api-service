package com.dreamaway.api.mapper;

import com.dreamaway.api.dto.Request.ListPropertyStepRequestDto;
import com.dreamaway.api.entity.Amenities;
import org.springframework.stereotype.Component;

@Component
public class AmenitiesMapper {

    public Amenities toEntity(ListPropertyStepRequestDto listPropertyStepRequestDto) {
        return Amenities.builder()
                .airConditioning(listPropertyStepRequestDto.getAirConditioning())
                .elevator(listPropertyStepRequestDto.getElevator())
                .dailyHousekeeping(listPropertyStepRequestDto.getDailyHousekeeping())
                .parking(listPropertyStepRequestDto.getParking())
                .powerBackup(listPropertyStepRequestDto.getPowerBackup())
                .freeWifi(listPropertyStepRequestDto.getFreeWifi())
                .smokingRooms(listPropertyStepRequestDto.getSmokingRooms())
                .roomService(listPropertyStepRequestDto.getRoomService())
                .laundryService(listPropertyStepRequestDto.getLaundryService())
                .wakeUpCall(listPropertyStepRequestDto.getWakeUpCall())
                .swimmingPool(listPropertyStepRequestDto.getSwimmingPool())
                .spa(listPropertyStepRequestDto.getSpa())
                .wellnessCenter(listPropertyStepRequestDto.getWellnessCenter())
                .gym(listPropertyStepRequestDto.getGym())
                .yogaRoom(listPropertyStepRequestDto.getYogaRoom())
                .meditationRoom(listPropertyStepRequestDto.getMeditationRoom())
                .salon(listPropertyStepRequestDto.getSalon())
                .steamRoom(listPropertyStepRequestDto.getSteamRoom())
                .hairDryer(listPropertyStepRequestDto.getHairDryer())
                .fireplace(listPropertyStepRequestDto.getFireplace())
                .iron(listPropertyStepRequestDto.getIron())
                .miniFridge(listPropertyStepRequestDto.getMiniFridge())
                .geyserWaterHeater(listPropertyStepRequestDto.getGeyserWaterHeater())
                .television(listPropertyStepRequestDto.getTelevision())
                .wardrobeCloset(listPropertyStepRequestDto.getWardrobeCloset())
                .locker(listPropertyStepRequestDto.getLocker())
                .workspace(listPropertyStepRequestDto.getWorkspace())
                .restaurant(listPropertyStepRequestDto.getRestaurant())
                .diningArea(listPropertyStepRequestDto.getDiningArea())
                .coffeeShop(listPropertyStepRequestDto.getCoffeeShop())
                .vegetarianCuisine(listPropertyStepRequestDto.getVegetarianCuisine())
                .cafeLounge(listPropertyStepRequestDto.getCafeLounge())
                .bar(listPropertyStepRequestDto.getBar())
                .inRoomDining(listPropertyStepRequestDto.getInRoomDining())
                .buffetService(listPropertyStepRequestDto.getBuffetService())
                .bbqFacilities(listPropertyStepRequestDto.getBbqFacilities())
                .cctvSurveillance(listPropertyStepRequestDto.getCctvSurveillance())
                .fireExtinguishers(listPropertyStepRequestDto.getFireExtinguishers())
                .smokeDetectors(listPropertyStepRequestDto.getSmokeDetectors())
                .securityAlarms(listPropertyStepRequestDto.getSecurityAlarms())
                .securityGuard(listPropertyStepRequestDto.getSecurityGuard())
                .doctorOnCall(listPropertyStepRequestDto.getDoctorOnCall())
                .emergencyExits(listPropertyStepRequestDto.getEmergencyExits())
                .keyCardAccess(listPropertyStepRequestDto.getKeyCardAccess())
                .reception(listPropertyStepRequestDto.getReception())
                .lawnGarden(listPropertyStepRequestDto.getLawnGarden())
                .lobbySeatingArea(listPropertyStepRequestDto.getLobbySeatingArea())
                .terraceRooftopAccess(listPropertyStepRequestDto.getTerraceRooftopAccess())
                .waitingArea(listPropertyStepRequestDto.getWaitingArea())
                .kidsPlayArea(listPropertyStepRequestDto.getKidsPlayArea())
                .library(listPropertyStepRequestDto.getLibrary())
                .gameRoom(listPropertyStepRequestDto.getGameRoom())
                .build();
    }

}
