package com.dreamaway.api.dto.Response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ListPropertyStepThreeFormDataResponseDto {

    private Boolean airConditioning;

    private Boolean elevator;

    private Boolean dailyHousekeeping;

    private Boolean parking;

    private Boolean powerBackup;

    private Boolean freeWifi;

    private Boolean smokingRooms;

    private Boolean roomService;

    private Boolean laundryService;

    private Boolean wakeUpCall;

    //Health and Wellness
    private Boolean swimmingPool;

    private Boolean spa;

    private Boolean wellnessCenter;

    private Boolean gym;

    private Boolean yogaRoom;

    private Boolean meditationRoom;

    private Boolean salon;

    private Boolean steamRoom;

    //Room Amenities
    private Boolean hairDryer;

    private Boolean fireplace;

    private Boolean iron;

    private Boolean miniFridge;

    private Boolean geyserWaterHeater;

    private Boolean television;

    private Boolean wardrobeCloset;

    private Boolean locker;

    private Boolean workspace;

    //Food and Drinks
    private Boolean restaurant;

    private Boolean diningArea;

    private Boolean coffeeShop;

    private Boolean vegetarianCuisine;

    private Boolean cafeLounge;

    private Boolean bar;

    private Boolean inRoomDining;

    private Boolean buffetService;

    private Boolean bbqFacilities;

    //Safety and Security
    private Boolean cctvSurveillance;

    private Boolean fireExtinguishers;

    private Boolean smokeDetectors;

    private Boolean securityAlarms;

    private Boolean securityGuard;

    private Boolean doctorOnCall;

    private Boolean emergencyExits;

    private Boolean keyCardAccess;

    //Common Area
    private Boolean reception;

    private Boolean lawnGarden;

    private Boolean lobbySeatingArea;

    private Boolean terraceRooftopAccess;

    private Boolean waitingArea;

    private Boolean kidsPlayArea;

    private Boolean library;

    private Boolean gameRoom;

}
