package com.dreamaway.api.service.implementations;

import com.dreamaway.api.dto.Request.*;
import com.dreamaway.api.dto.Response.UserDetailsResponseDto;
import com.dreamaway.api.dto.Response.UserGetEditProfileDetailsResponseDto;
import com.dreamaway.api.dto.Response.UserLoginResponseDto;
import com.dreamaway.api.dto.Response.UserSignUpResponseDto;
import com.dreamaway.api.entity.File;
import com.dreamaway.api.entity.User;
import com.dreamaway.api.entity.UserPasswordOtp;
import com.dreamaway.api.enums.Gender;
import com.dreamaway.api.event.ResetPasswordEvent;
import com.dreamaway.api.event.UserSignUpEvent;
import com.dreamaway.api.exception.InvalidOtpException;
import com.dreamaway.api.exception.UserAlreadyExistsException;
import com.dreamaway.api.mapper.UserMapper;
import com.dreamaway.api.repository.UserRepository;
import com.dreamaway.api.service.interfaces.IFileUploadService;
import com.dreamaway.api.service.interfaces.IUserService;
import com.dreamaway.api.utils.AppUtil;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.Objects;

@Service
public class UserService implements IUserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UserMapper userMapper;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final IFileUploadService fileUploadService;
    private final ApplicationEventPublisher applicationEventPublisher;

    public UserService(UserRepository userRepository,
                       BCryptPasswordEncoder bCryptPasswordEncoder,
                       UserMapper userMapper,
                       AuthenticationManager authenticationManager,
                       JwtService jwtService,
                       IFileUploadService fileUploadService,
                       ApplicationEventPublisher applicationEventPublisher
    ) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.userMapper = userMapper;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.fileUploadService = fileUploadService;
        this.applicationEventPublisher = applicationEventPublisher;
    }

    public UserSignUpResponseDto registerUser(UserSignUpRequestDto userSignUpRequestDto) {
        if (userRepository.existsByUserName(userSignUpRequestDto.getUserName())) {
            throw new UserAlreadyExistsException("User already exists with email " + userSignUpRequestDto.getUserName());
        }
        User user = userMapper.toEntity(userSignUpRequestDto);
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        applicationEventPublisher.publishEvent(new UserSignUpEvent(this, user));
        return userMapper.toUserSignUpResponse(user);
    }

    @Override
    public UserLoginResponseDto verify(UserLoginRequestDto userLoginRequestDto) {
        if (!userRepository.existsByUserName(userLoginRequestDto.getUserName())) {
            throw new UsernameNotFoundException("Email not found in our records,please signup before login");
        }
        Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(userLoginRequestDto.getUserName(), userLoginRequestDto.getPassword())
        );
        User user = userRepository.findByUserName(userLoginRequestDto.getUserName());
        if (authenticate.isAuthenticated()) {
            String token = jwtService.generateToken(user);
            return userMapper.toUserLoginResponse(user, token);
        }
        return null;
    }

    @Override
    public void sendResetPasswordOtp(UserNameRequestDto userNameRequestDto) {
        User user = userRepository.findByUserName(userNameRequestDto.getUserName());
        if (user == null) {
            throw new UsernameNotFoundException("Email not found in our records. Please sign up to proceed.");
        }
        UserPasswordOtp userPasswordOtp = user.getUserPasswordOtp();
        if (userPasswordOtp != null && !userPasswordOtp.isExpired()) {
            throw new RuntimeException("Reset password has already been sent, please wait until OTP expires.");
        }
        userPasswordOtp = UserPasswordOtp.builder()
                .otp(AppUtil.generateOtp())
                .expiryTime(LocalDateTime.now().plusMinutes(5))
                .build();
        user.setUserPasswordOtp(userPasswordOtp);
        userRepository.save(user);
        applicationEventPublisher.publishEvent(new ResetPasswordEvent(this, user));
    }

    @Override
    public String verifyResetPasswordOtp(VerifyPasswordOtpRequestDto verifyPasswordOtpRequestDto) {
        User user = userRepository.findByUserName(verifyPasswordOtpRequestDto.getUserName());
        UserPasswordOtp userPasswordOtp = user.getUserPasswordOtp();
        if (userPasswordOtp == null || userPasswordOtp.isExpired() || !(userPasswordOtp.getOtp().equals(verifyPasswordOtpRequestDto.getOtp()))) {
            throw new InvalidOtpException("Invalid OTP.Please try again");
        }
        String verificationToken = AppUtil.generateUniqueId();
        userPasswordOtp.setVerificationToken(verificationToken);
        user.setUserPasswordOtp(userPasswordOtp);
        userRepository.save(user);
        return verificationToken;
    }

    @Override
    public void resetPasswordAfterVerification(ResetPasswordAfterVerificationRequestDto resetPasswordAfterVerificationRequestDto) {
        User user = userRepository.findByUserName(resetPasswordAfterVerificationRequestDto.getUserName());
        UserPasswordOtp userPasswordOtp = user.getUserPasswordOtp();
        if (userPasswordOtp == null || !(userPasswordOtp.getVerificationToken().equals(resetPasswordAfterVerificationRequestDto.getVerificationToken()))) {
            throw new RuntimeException("Please verify your email before resetting your password.");
        }
        user.setPassword(bCryptPasswordEncoder.encode(resetPasswordAfterVerificationRequestDto.getPassword()));
        user.setUserPasswordOtp(null);
        userRepository.save(user);
    }

    @Override
    public UserDetailsResponseDto getUserDetails(UserNameRequestDto userNameRequestDto) {
        User user = userRepository.findByUserName(userNameRequestDto.getUserName());
        if (user == null) {
            throw new UsernameNotFoundException("Given User not found in our records.");
        }
        return userMapper.toUserDetailsResponse(user);
    }

    @Override
    public UserGetEditProfileDetailsResponseDto getEditProfileDetails(UserNameRequestDto userNameRequestDto) {
        User user = userRepository.findByUserName(userNameRequestDto.getUserName());
        if (user == null) {
            throw new UsernameNotFoundException("Given User not found in our records.");
        }
        return userMapper.toUserEditProfileDetailsResponseDto(user);
    }

    @Override
    public UserDetailsResponseDto updateProfileDetails(UserUpdateProfileRequestDto userUpdateProfileRequestDto) {
        User user = userRepository.findByUserName(userUpdateProfileRequestDto.getUserName());
        if (user == null) {
            throw new UsernameNotFoundException("Given User not found in our records.");
        }
        user.setFirstName(AppUtil.formattedValue(userUpdateProfileRequestDto.getFirstName()));
        user.setLastName(AppUtil.formattedValue(userUpdateProfileRequestDto.getLastName()));
        user.setDateOfBirth((userUpdateProfileRequestDto.getDateOfBirth() != null) ? AppUtil.toEpoch(userUpdateProfileRequestDto.getDateOfBirth()) : null);
        user.setBio(AppUtil.formattedValue(userUpdateProfileRequestDto.getBio()));
        user.setGender(Gender.fromValue(userUpdateProfileRequestDto.getGender().getValue()));
        user.setSecondaryEmail(AppUtil.formattedValue(userUpdateProfileRequestDto.getSecondaryEmail()));
        user.setCountryCode(AppUtil.formattedValue(userUpdateProfileRequestDto.getCountryCode()));
        user.setMobileNumber(AppUtil.formattedValue(userUpdateProfileRequestDto.getMobileNumber()));
        user.setEmergencyContactCountryCode(AppUtil.formattedValue(userUpdateProfileRequestDto.getEmergencyContactCountryCode()));
        user.setEmergencyContactNumber(AppUtil.formattedValue(userUpdateProfileRequestDto.getEmergencyContactNumber()));
        user.setCountry(AppUtil.formattedValue(userUpdateProfileRequestDto.getCountry()));
        user.setState(AppUtil.formattedValue(userUpdateProfileRequestDto.getState()));
        user.setCity(AppUtil.formattedValue(userUpdateProfileRequestDto.getCity()));
        user.setPostalCode(AppUtil.formattedValue(userUpdateProfileRequestDto.getPostalCode()));
        user.setAddress1(AppUtil.formattedValue(userUpdateProfileRequestDto.getAddress1()));
        user.setAddress2(AppUtil.formattedValue(userUpdateProfileRequestDto.getAddress2()));
        userRepository.save(user);
        return userMapper.toUserDetailsResponse(user);
    }

    @Override
    public String updateProfilePicture(UpdateProfilePictureRequestDto updateProfilePictureRequestDto) {
        MultipartFile profilePictureFile = updateProfilePictureRequestDto.getProfilePicture();
        try {
            if (profilePictureFile == null) {
                throw new RuntimeException("Please provide a profile picture.");
            }
            User user = userRepository.findByUserName(updateProfilePictureRequestDto.getUserName());
            if (user == null) {
                throw new UsernameNotFoundException("Given User not found in our records.");
            }
            File previousProfilePicture = user.getProfilePicture();
            String destinationFilePath = Objects.requireNonNull(profilePictureFile.getOriginalFilename()).replaceAll("\\s+", "_");
            String destinationFileName = AppUtil.getCurrentLoggedInUserId() + "-" + AppUtil.generateUniqueId() + "-" + destinationFilePath;
            File profilePictureFileInfo = fileUploadService.uploadFile(profilePictureFile, destinationFileName);
            user.setProfilePicture(profilePictureFileInfo);
            userRepository.save(user);
            fileUploadService.deleteFile(previousProfilePicture, true);
            return fileUploadService.getFileUrl(profilePictureFileInfo.getFileKey());
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

}