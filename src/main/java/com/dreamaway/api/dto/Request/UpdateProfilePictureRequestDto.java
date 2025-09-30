package com.dreamaway.api.dto.Request;

import com.dreamaway.api.annotation.ValidFileSize;
import com.dreamaway.api.annotation.ValidFileType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
@Builder
public class UpdateProfilePictureRequestDto {

    @NotBlank(message = "Email should not be blank")
    @Email(message = "Email should be valid")
    private String userName;


    @NotNull(message = "Please upload the image")
    @ValidFileSize(maxSize = 10 * 1024 * 1024,message = "File size should not be more than 10MB")
    @ValidFileType(allowed = {"image/jpeg", "image/jpg", "image/png"})
    private MultipartFile profilePicture;

}
