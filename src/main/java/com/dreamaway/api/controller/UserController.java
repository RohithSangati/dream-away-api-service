package com.dreamaway.api.controller;

import com.dreamaway.api.dto.Request.*;
import com.dreamaway.api.dto.Response.UserDetailsResponseDto;
import com.dreamaway.api.dto.Response.UserGetEditProfileDetailsResponseDto;
import com.dreamaway.api.dto.Response.UserLoginResponseDto;
import com.dreamaway.api.dto.Response.UserSignUpResponseDto;
import com.dreamaway.api.enums.ApiResponseCustomCode;
import com.dreamaway.api.exception.BindingResultException;
import com.dreamaway.api.service.interfaces.IUserService;
import com.dreamaway.api.utils.ApiResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@Slf4j
@RestController
@RequestMapping("/users")
public class UserController {

    private final IUserService userService;

    public UserController(IUserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<UserSignUpResponseDto>> signUp(@Valid @RequestBody UserSignUpRequestDto userSignUpRequestDto) {
        UserSignUpResponseDto userResponseDto = userService.registerUser(userSignUpRequestDto);
        log.info("Signup successful for user: {}", userResponseDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully signed up,please login to continue", ApiResponseCustomCode.CREATED, userResponseDto));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<UserLoginResponseDto>> login(@Valid @RequestBody UserLoginRequestDto userLoginRequestDto) {
        UserLoginResponseDto userLoginResponseDto = userService.verify(userLoginRequestDto);
        if (Objects.isNull(userLoginResponseDto)) {
            log.info("Login failed for user: {}", userLoginRequestDto.getUserName());
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(ApiResponse.error("Invalid password given,please check!", ApiResponseCustomCode.INVALID_CREDENTIALS, null));
        } else {
            log.info("Login successful for user: {}", userLoginRequestDto.getUserName());
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(ApiResponse.success("Logged in successfully!", ApiResponseCustomCode.SUCCESS, userLoginResponseDto));
        }
    }

    @PostMapping("/sendResetPasswordOtp")
    public ResponseEntity<ApiResponse<Void>> sendResetPasswordOtp(@Valid @RequestBody UserNameRequestDto userNameRequestDto) {
        userService.sendResetPasswordOtp(userNameRequestDto);
        log.info("Reset Password otp sent successfully for user: {}", userNameRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("An OTP has been sent to your email. Please enter it to reset your password.", ApiResponseCustomCode.SUCCESS, null));
    }

    @PostMapping("/verifyResetPasswordOtp")
    public ResponseEntity<ApiResponse<String>> verifyResetPasswordOtp(@Valid @RequestBody VerifyPasswordOtpRequestDto verifyPasswordOtpRequestDto) {
        String verificationToken = userService.verifyResetPasswordOtp(verifyPasswordOtpRequestDto);
        log.info("Otp for reset password verified successfully for user: {}", verifyPasswordOtpRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("OTP verified successfully. Please reset your password.", ApiResponseCustomCode.SUCCESS, verificationToken));
    }

    @PostMapping("/resetPasswordAfterVerification")
    public ResponseEntity<ApiResponse<Void>> resetPasswordAfterVerification(@Valid @RequestBody ResetPasswordAfterVerificationRequestDto resetPasswordAfterVerificationRequestDto) {
        userService.resetPasswordAfterVerification(resetPasswordAfterVerificationRequestDto);
        log.info("Password reset successfully done for user: {}", resetPasswordAfterVerificationRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Your password has been reset successfully. Please log in to continue.", ApiResponseCustomCode.SUCCESS, null));
    }

    @PostMapping("/getUserDetails")
    public ResponseEntity<ApiResponse<UserDetailsResponseDto>> getUserDetails(@Valid @RequestBody UserNameRequestDto userNameRequestDto) {
        UserDetailsResponseDto userDetailsResponseDto = userService.getUserDetails(userNameRequestDto);
        log.info("Successfully fetched user details for user: {}", userNameRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully fetched user details", ApiResponseCustomCode.SUCCESS, userDetailsResponseDto));
    }

    @PostMapping("/getEditProfileDetails")
    public ResponseEntity<ApiResponse<UserGetEditProfileDetailsResponseDto>> getEditProfileDetails(@Valid @RequestBody UserNameRequestDto userNameRequestDto) {
        UserGetEditProfileDetailsResponseDto userGetEditProfileDetailsResponseDto = userService.getEditProfileDetails(userNameRequestDto);
        log.info("Successfully fetched edit profile details for user: {}", userNameRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully fetched edit profile details", ApiResponseCustomCode.SUCCESS, userGetEditProfileDetailsResponseDto));
    }

    @PostMapping("/updateProfileDetails")
    public ResponseEntity<ApiResponse<UserDetailsResponseDto>> updateProfileDetails(@Valid @RequestBody UserUpdateProfileRequestDto userUpdateProfileRequestDto) {
        UserDetailsResponseDto userDetailsResponseDto = userService.updateProfileDetails(userUpdateProfileRequestDto);
        log.info("Successfully updated profile details for user: {}", userUpdateProfileRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully updated profile details", ApiResponseCustomCode.SUCCESS, userDetailsResponseDto));
    }

    @PostMapping(value = "/updateProfilePicture", consumes = "multipart/form-data")
    public ResponseEntity<ApiResponse<String>> updateProfilePicture(@Valid @ModelAttribute UpdateProfilePictureRequestDto updateProfilePictureRequestDto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            throw new BindingResultException(bindingResult);
        }
        String profileUrl = userService.updateProfilePicture(updateProfilePictureRequestDto);
        log.info("Successfully updated profile picture for user: {}", updateProfilePictureRequestDto.getUserName());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Successfully updated profile picture", ApiResponseCustomCode.SUCCESS, profileUrl));
    }

}