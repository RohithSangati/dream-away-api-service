package com.dreamaway.api.dto.Request;

import com.dreamaway.api.annotation.ValidFileSize;
import com.dreamaway.api.annotation.ValidFileType;
import com.dreamaway.api.enums.BedType;
import com.dreamaway.api.enums.RoomType;
import com.dreamaway.api.validator.groups.ListPropertyStep4;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
@Builder
public class RoomRequestDto {

    @NotBlank(message = "Room name should not be blank", groups = {ListPropertyStep4.class})
    private String name;

    @NotNull(message = "Room count should not be blank", groups = {ListPropertyStep4.class})
    @Max(value = 1000, message = "Room count should not exceed 1000", groups = {ListPropertyStep4.class})
    @Min(value = 1, message = "Room count should not less than 1", groups = {ListPropertyStep4.class})
    private Integer count;

    @NotNull(message = "Room type should not be blank", groups = {ListPropertyStep4.class})
    @Enumerated(EnumType.STRING)
    private RoomType roomType;

    @NotNull(message = "Bed type should not be blank", groups = {ListPropertyStep4.class})
    @Enumerated(EnumType.STRING)
    private BedType bedType;

    @NotBlank(message = "Room description should not be blank", groups = {ListPropertyStep4.class})
    @Size(max = 1000, message = "Room description should not exceed 500 characters", groups = {ListPropertyStep4.class})
    private String description;

    @NotNull(message = "Do you provide extra bed? should not be blank", groups = {ListPropertyStep4.class})
    private Boolean isExtraBedProviding;

    @NotNull(message = "Maximum Adults should not be blank", groups = {ListPropertyStep4.class})
    @Max(value = 50, message = "Maximum Adults should not exceed 50", groups = {ListPropertyStep4.class})
    @Min(value = 0, message = "Maximum Adults should not less than 0", groups = {ListPropertyStep4.class})
    private Integer maximumAdults;

    @NotNull(message = "Maximum Children should not be blank", groups = {ListPropertyStep4.class})
    @Max(value = 50, message = "Maximum Children should not exceed 50", groups = {ListPropertyStep4.class})
    @Min(value = 0, message = "Maximum Children should not less than 0", groups = {ListPropertyStep4.class})
    private Integer maximumChildren;

    @NotNull(message = "Maximum Occupancy should not be blank", groups = {ListPropertyStep4.class})
    @Max(value = 50, message = "Maximum Occupancy should not exceed 50", groups = {ListPropertyStep4.class})
    @Min(value = 1, message = "Maximum Occupancy should not less than 1", groups = {ListPropertyStep4.class})
    private Integer maximumOccupancy;

    @NotNull(message = "Price should not be blank", groups = {ListPropertyStep4.class})
    @Min(value = 1, message = "Price should not less than 1", groups = {ListPropertyStep4.class})
    private Long price;

    @NotNull(message = "At least three images are required for the room", groups = {ListPropertyStep4.class})
    @Size(min = 3, message = "At least three images are required for the room", groups = {ListPropertyStep4.class})
    @ValidFileSize(maxSize = 10 * 1024 * 1024, message = "File size should not be more than 10MB", groups = {ListPropertyStep4.class})
    @ValidFileType(allowed = {"image/jpeg", "image/jpg", "image/png"}, groups = {ListPropertyStep4.class})
    private List<MultipartFile> images;

}
