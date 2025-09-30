package com.dreamaway.api.dto.Request;

import com.dreamaway.api.annotation.ValidFileSize;
import com.dreamaway.api.annotation.ValidFileType;
import com.dreamaway.api.annotation.ValidPhoneNumber;
import com.dreamaway.api.enums.CancellationPolicy;
import com.dreamaway.api.enums.HotelStarRating;
import com.dreamaway.api.enums.PropertyType;
import com.dreamaway.api.validator.groups.*;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
@Builder
@ValidPhoneNumber(
        countryCodeField = "countryCode",
        phoneNumberField = "mobileNumber",
        groups = {ListPropertyStep2.class}
)
public class ListPropertyStepRequestDto {

    @NotBlank(message = "User name should not be blank")
    private String userName;

    @NotNull(message = "Hotel id should not be blank", groups = {ListPropertyStep2.class, ListPropertyStep3.class, ListPropertyStep4.class, ListPropertyStep5.class, ListPropertyUpdateStep6.class,ListPropertyStep6.class, ListPropertyStep7.class})
    private Long hotelId;

    @NotNull(message = "Property Type should not be blank", groups = {ListPropertyStep1.class})
    private PropertyType propertyType;

    @NotBlank(message = "Property Name should not be blank", groups = {ListPropertyStep2.class})
    @Size(max = 300, message = "Property Name should not exceed more than 300 Characters", groups = {ListPropertyStep2.class})
    private String name;

    @NotNull(message = "Rating should not be blank", groups = {ListPropertyStep2.class})
    private HotelStarRating rating;

    @NotBlank(message = "Mobile Country Code should not be blank", groups = {ListPropertyStep2.class})
    private String countryCode;

    @NotBlank(message = "Mobile Number should not be blank", groups = {ListPropertyStep2.class})
    private String mobileNumber;

    @NotBlank(message = "City should not be blank", groups = {ListPropertyStep2.class})
    @Size(max = 50, message = "City should not exceed more than 50 Characters")
    private String city;

    @Pattern(
            regexp = "^$|^[0-9]{5,6}$",
            message = "Postal code should be exactly 5 or 6 digits",
            groups = {ListPropertyStep2.class}
    )
    @NotBlank(message = "Postal Code should not be blank", groups = {ListPropertyStep2.class})
    private String postalCode;

    @NotBlank(message = "Address should not be blank", groups = {ListPropertyStep2.class})
    @Size(max = 300, message = "Property Name should not exceed more than 300 Characters", groups = {ListPropertyStep2.class})
    private String address;

    //Basic Services
    @NotNull(message = "Air Conditioning should not be blank", groups = {ListPropertyStep3.class})
    private Boolean airConditioning;

    @NotNull(message = "Elevator / Lift should not be blank", groups = {ListPropertyStep3.class})
    private Boolean elevator;

    @NotNull(message = "Daily Housekeeping should not be blank", groups = {ListPropertyStep3.class})
    private Boolean dailyHousekeeping;

    @NotNull(message = "Parking should not be blank", groups = {ListPropertyStep3.class})
    private Boolean parking;

    @NotNull(message = "Power Backup should not be blank", groups = {ListPropertyStep3.class})
    private Boolean powerBackup;

    @NotNull(message = "Free Wi-Fi should not be blank", groups = {ListPropertyStep3.class})
    private Boolean freeWifi;

    @NotNull(message = "Smoking Rooms should not be blank", groups = {ListPropertyStep3.class})
    private Boolean smokingRooms;

    @NotNull(message = "Room Service should not be blank", groups = {ListPropertyStep3.class})
    private Boolean roomService;

    @NotNull(message = "Laundry Service should not be blank", groups = {ListPropertyStep3.class})
    private Boolean laundryService;

    @NotNull(message = "Wake-up Call Service should not be blank", groups = {ListPropertyStep3.class})
    private Boolean wakeUpCall;

    //Health and Wellness
    @NotNull(message = "Swimming Pool should not be blank", groups = {ListPropertyStep3.class})
    private Boolean swimmingPool;

    @NotNull(message = "Spa should not be blank", groups = {ListPropertyStep3.class})
    private Boolean spa;

    @NotNull(message = "Wellness Center should not be blank", groups = {ListPropertyStep3.class})
    private Boolean wellnessCenter;

    @NotNull(message = "Gym should not be blank", groups = {ListPropertyStep3.class})
    private Boolean gym;

    @NotNull(message = "Yoga Room should not be blank", groups = {ListPropertyStep3.class})
    private Boolean yogaRoom;

    @NotNull(message = "Meditation Room should not be blank", groups = {ListPropertyStep3.class})
    private Boolean meditationRoom;

    @NotNull(message = "Salon should not be blank", groups = {ListPropertyStep3.class})
    private Boolean salon;

    @NotNull(message = "Steam Room should not be blank", groups = {ListPropertyStep3.class})
    private Boolean steamRoom;

    //Room Amenities
    @NotNull(message = "Hair Dryer should not be blank", groups = {ListPropertyStep3.class})
    private Boolean hairDryer;

    @NotNull(message = "Fireplace should not be blank", groups = {ListPropertyStep3.class})
    private Boolean fireplace;

    @NotNull(message = "Iron should not be blank", groups = {ListPropertyStep3.class})
    private Boolean iron;

    @NotNull(message = "Mini Fridge should not be blank", groups = {ListPropertyStep3.class})
    private Boolean miniFridge;

    @NotNull(message = "Geyser / Water Heater should not be blank", groups = {ListPropertyStep3.class})
    private Boolean geyserWaterHeater;

    @NotNull(message = "Television should not be blank", groups = {ListPropertyStep3.class})
    private Boolean television;

    @NotNull(message = "Wardrobe / Closet should not be blank", groups = {ListPropertyStep3.class})
    private Boolean wardrobeCloset;

    @NotNull(message = "Locker should not be blank", groups = {ListPropertyStep3.class})
    private Boolean locker;

    @NotNull(message = "Desk / Workspace should not be blank", groups = {ListPropertyStep3.class})
    private Boolean workspace;

    //Food and Drinks
    @NotNull(message = "Restaurant should not be blank", groups = {ListPropertyStep3.class})
    private Boolean restaurant;

    @NotNull(message = "Dining Area should not be blank", groups = {ListPropertyStep3.class})
    private Boolean diningArea;

    @NotNull(message = "Coffee Shop should not be blank", groups = {ListPropertyStep3.class})
    private Boolean coffeeShop;

    @NotNull(message = "Vegetarian Cuisine should not be blank", groups = {ListPropertyStep3.class})
    private Boolean vegetarianCuisine;

    @NotNull(message = "Cafe / Lounge should not be blank", groups = {ListPropertyStep3.class})
    private Boolean cafeLounge;

    @NotNull(message = "Bar should not be blank", groups = {ListPropertyStep3.class})
    private Boolean bar;

    @NotNull(message = "In-Room Dining should not be blank", groups = {ListPropertyStep3.class})
    private Boolean inRoomDining;

    @NotNull(message = "Buffet Service should not be blank", groups = {ListPropertyStep3.class})
    private Boolean buffetService;

    @NotNull(message = "BBQ Facilities should not be blank", groups = {ListPropertyStep3.class})
    private Boolean bbqFacilities;

    //Safety and Security
    @NotNull(message = "CCTV Surveillance should not be blank", groups = {ListPropertyStep3.class})
    private Boolean cctvSurveillance;

    @NotNull(message = "Fire Extinguishers should not be blank", groups = {ListPropertyStep3.class})
    private Boolean fireExtinguishers;

    @NotNull(message = "Smoke Detectors should not be blank", groups = {ListPropertyStep3.class})
    private Boolean smokeDetectors;

    @NotNull(message = "Security Alarms should not be blank", groups = {ListPropertyStep3.class})
    private Boolean securityAlarms;

    @NotNull(message = "24x7 Security Guard should not be blank", groups = {ListPropertyStep3.class})
    private Boolean securityGuard;

    @NotNull(message = "Doctor on Call should not be blank", groups = {ListPropertyStep3.class})
    private Boolean doctorOnCall;

    @NotNull(message = "Emergency Exits should not be blank", groups = {ListPropertyStep3.class})
    private Boolean emergencyExits;

    @NotNull(message = "Electronic Key Card Access should not be blank", groups = {ListPropertyStep3.class})
    private Boolean keyCardAccess;

    //Common Area
    @NotNull(message = "Reception should not be blank", groups = {ListPropertyStep3.class})
    private Boolean reception;

    @NotNull(message = "Lawn/Garden should not be blank", groups = {ListPropertyStep3.class})
    private Boolean lawnGarden;

    @NotNull(message = "Lobby Seating Area should not be blank", groups = {ListPropertyStep3.class})
    private Boolean lobbySeatingArea;

    @NotNull(message = "Terrace/Rooftop Access should not be blank", groups = {ListPropertyStep3.class})
    private Boolean terraceRooftopAccess;

    @NotNull(message = "Waiting Area should not be blank", groups = {ListPropertyStep3.class})
    private Boolean waitingArea;

    @NotNull(message = "Kids Play Area should not be blank", groups = {ListPropertyStep3.class})
    private Boolean kidsPlayArea;

    @NotNull(message = "Library should not be blank", groups = {ListPropertyStep3.class})
    private Boolean library;

    @NotNull(message = "Game Room should not be blank", groups = {ListPropertyStep3.class})
    private Boolean gameRoom;

    @Valid
    @NotNull(message = "At least one room type should be added", groups = {ListPropertyStep4.class})
    @Size(min = 1, message = "At leat one room type should be added", groups = {ListPropertyStep4.class})
    private List<RoomRequestDto> rooms;

    @NotNull(message = "At least five images are required for the property", groups = {ListPropertyStep5.class})
    @Size(min = 5, message = "At least five images are required for the property", groups = {ListPropertyStep5.class})
    @ValidFileSize(maxSize = 10 * 1024 * 1024, message = "File size should not be more than 10MB", groups = {ListPropertyStep5.class})
    @ValidFileType(allowed = {"image/jpeg", "image/jpg", "image/png"}, groups = {ListPropertyStep5.class})
    private List<MultipartFile> images;

    @NotNull(message = "CheckIn Time should not be blank", groups = {ListPropertyStep6.class,ListPropertyUpdateStep6.class})
    @Min(value = 10, message = "CheckIn time should not be less than 10:00 AM", groups = {ListPropertyStep6.class,ListPropertyUpdateStep6.class})
    @Max(value = 15, message = "CheckIn time should not be greater than 03:00 PM", groups = {ListPropertyStep6.class,ListPropertyUpdateStep6.class})
    private Integer checkInTime;

    @NotNull(message = "CheckOut Time should not be blank", groups = {ListPropertyStep6.class,ListPropertyUpdateStep6.class})
    @Min(value = 8, message = "CheckOut time should not be less than 8:00 AM", groups = {ListPropertyStep6.class,ListPropertyUpdateStep6.class})
    @Max(value = 12, message = "Check In time should not be greater than 12:00 PM", groups = {ListPropertyStep6.class,ListPropertyUpdateStep6.class})
    private Integer checkOutTime;

    @NotNull(message = "Cancellation policy should not be blank", groups = {ListPropertyStep6.class,ListPropertyUpdateStep6.class})
    @Enumerated(EnumType.STRING)
    private CancellationPolicy cancellationPolicy;

    @NotNull(message = "Please upload the Policy Document", groups = {ListPropertyStep6.class})
    @ValidFileSize(maxSize = 20 * 1024 * 1024, message = "File size should not be more than 20MB", groups = {ListPropertyStep6.class})
    @ValidFileType(allowed = {"application/pdf"}, groups = {ListPropertyStep6.class})
    private MultipartFile policyDocument;

    @NotBlank(message = "Account Number should not be blank", groups = {ListPropertyStep7.class})
    private String accountNumber;

    @NotBlank(message = "IFSC code should not be blank", groups = {ListPropertyStep7.class})
    private String ifscCode;

    @NotBlank(message = "Bank name should not be blank", groups = {ListPropertyStep7.class})
    private String bankName;

}
