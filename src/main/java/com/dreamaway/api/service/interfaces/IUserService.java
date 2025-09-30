package com.dreamaway.api.service.interfaces;

import com.dreamaway.api.dto.Request.*;
import com.dreamaway.api.dto.Response.UserDetailsResponseDto;
import com.dreamaway.api.dto.Response.UserGetEditProfileDetailsResponseDto;
import com.dreamaway.api.dto.Response.UserLoginResponseDto;
import com.dreamaway.api.dto.Response.UserSignUpResponseDto;


public interface IUserService {

    public UserSignUpResponseDto registerUser(UserSignUpRequestDto userSignUpRequestDto);

    public UserLoginResponseDto verify(UserLoginRequestDto userLoginRequestDto);

    public void sendResetPasswordOtp(UserNameRequestDto userNameRequestDto);

    public String verifyResetPasswordOtp(VerifyPasswordOtpRequestDto  verifyPasswordOtpRequestDto);

    public void resetPasswordAfterVerification(ResetPasswordAfterVerificationRequestDto  resetPasswordAfterVerificationRequestDto);

    public UserDetailsResponseDto getUserDetails(UserNameRequestDto userNameRequestDto);

    public UserGetEditProfileDetailsResponseDto getEditProfileDetails(UserNameRequestDto userNameRequestDto);

    public UserDetailsResponseDto updateProfileDetails(UserUpdateProfileRequestDto userUpdateProfileRequestDto);

    public String updateProfilePicture(UpdateProfilePictureRequestDto updateProfilePictureRequestDto);
}