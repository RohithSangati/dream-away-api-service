package com.dreamaway.api.entity;


import com.dreamaway.api.enums.BedType;
import com.dreamaway.api.enums.RoomType;
import com.dreamaway.api.utils.AppUtil;
import jakarta.persistence.*;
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
@Table(name = "rooms")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Room name should not be blank")
    private String name;

    @NotNull(message = "Room count should not be blank")
    @Max(value = 1000, message = "Room count should not exceed 1000")
    @Min(value = 1, message = "Room count should not less than 1")
    private Integer count;

    @NotNull(message = "Room type should not be blank")
    @Enumerated(EnumType.STRING)
    private RoomType roomType;

    @NotNull(message = "Bed type should not be blank")
    @Enumerated(EnumType.STRING)
    private BedType bedType;

    @NotBlank(message = "Room description should not be blank")
    @Size(max = 1000, message = "Room description should not exceed 500 characters")
    private String description;

    @NotNull(message = "Do you provide extra bed? should not be blank")
    private Boolean isExtraBedProviding;

    @NotNull(message = "Maximum Adults should not be blank")
    @Max(value = 50, message = "Maximum Adults should not exceed 50")
    @Min(value = 0, message = "Maximum Adults should not less than 0")
    private Integer maximumAdults;

    @NotNull(message = "Maximum Children should not be blank")
    @Max(value = 50, message = "Maximum Children should not exceed 50")
    @Min(value = 0, message = "Maximum Children should not less than 0")
    private Integer maximumChildren;

    @NotNull(message = "Maximum Occupancy should not be blank")
    @Max(value = 50, message = "Maximum Occupancy should not exceed 50")
    @Min(value = 1, message = "Maximum Occupancy should not less than 1")
    private Integer maximumOccupancy;

    @NotNull(message = "Price should not be blank")
    @Min(value = 1, message = "Price should not less than 1")
    private Long price;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinTable(
            name = "room_files",
            joinColumns = @JoinColumn(name = "room_id"),
            inverseJoinColumns = @JoinColumn(name = "file_id")
    )
    private List<File> images = new ArrayList<>();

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
