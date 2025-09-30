package com.dreamaway.api.entity;


import com.dreamaway.api.enums.*;
import com.dreamaway.api.utils.AppUtil;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "hotels")
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", referencedColumnName = "id")
    private User owner;

    @Enumerated(EnumType.STRING)
    private PropertyType propertyType;

    @Enumerated(EnumType.STRING)
    private HotelStatus status;

    @Size(max = 300, message = "Property Name should not exceed more than 300 Characters")
    private String name;

    private HotelStarRating rating;

    private String countryCode;

    private String mobileNumber;

    @Size(max = 50, message = "City should not exceed more than 50 Characters")
    private String city;

    @Pattern(
            regexp = "^$|^[0-9]{5,6}$",
            message = "Postal code should be exactly 5 or 6 digits"
    )
    private String postalCode;

    @Size(max = 300, message = "Property Name should not exceed more than 300 Characters")
    private String address;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "amenities_id", referencedColumnName = "id")
    private Amenities amenities;

    @Column(nullable = false, updatable = false)
    private Long createdOn;

    @Column(nullable = false)
    private Long updatedOn;

    @Column(nullable = false, updatable = false)
    private String createdBy;

    @Column(nullable = false)
    private String updatedBy;

    @Enumerated(EnumType.STRING)
    private HotelStep step;

    @Valid
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinTable(
            name = "hotel_rooms",
            joinColumns = @JoinColumn(name = "hotel_id"),
            inverseJoinColumns = @JoinColumn(name = "room_id")
    )
    private List<Room> rooms = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinTable(
            name = "hotel_files",
            joinColumns = @JoinColumn(name = "hotel_id"),
            inverseJoinColumns = @JoinColumn(name = "file_id")
    )
    private List<File> images = new ArrayList<>();

    @Min(value = 10, message = "CheckIn time should not be less than 10:00 AM")
    @Max(value = 15, message = "CheckIn time should not be greater than 03:00 PM")
    private Integer checkInTime;

    @Min(value = 8, message = "CheckOut time should not be less than 8:00 AM")
    @Max(value = 12, message = "Check In time should not be greater than 12:00 PM")
    private Integer checkOutTime;

    @Enumerated(EnumType.STRING)
    private CancellationPolicy cancellationPolicy;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "policy_doc_id", referencedColumnName = "id")
    private File policyDocument;

    private String accountNumber;

    private String ifscCode;

    private String bankName;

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
