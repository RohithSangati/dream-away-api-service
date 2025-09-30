package com.dreamaway.api.entity;

import com.dreamaway.api.utils.AppUtil;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "amenities")
public class Amenities {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Basic Services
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

    @Column(nullable = false, updatable = false)
    private Long createdOn;

    @Column(nullable = false)
    private Long updatedOn;

    @Column(nullable = false, updatable = false)
    private String createdBy;

    @Column(nullable = false)
    private String updatedBy;

    @PrePersist
    public void prePersist() {
        long currentTime = System.currentTimeMillis();
        this.createdOn = currentTime;
        this.updatedOn = currentTime;
        String currentUserId = AppUtil.getCurrentLoggedInUserId();
        this.createdBy = currentUserId;
        this.updatedBy = currentUserId;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedOn = System.currentTimeMillis();
        this.updatedBy = AppUtil.getCurrentLoggedInUserId();
    }

}
