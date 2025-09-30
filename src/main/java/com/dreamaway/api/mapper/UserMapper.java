package com.dreamaway.api.mapper;


import com.dreamaway.api.dto.Request.UserSignUpRequestDto;
import com.dreamaway.api.dto.Response.UserDetailsResponseDto;
import com.dreamaway.api.dto.Response.UserGetEditProfileDetailsResponseDto;
import com.dreamaway.api.dto.Response.UserLoginResponseDto;
import com.dreamaway.api.dto.Response.UserSignUpResponseDto;
import com.dreamaway.api.entity.Role;
import com.dreamaway.api.entity.Settings;
import com.dreamaway.api.entity.User;
import com.dreamaway.api.enums.RoleName;
import com.dreamaway.api.repository.RoleRepository;
import com.dreamaway.api.service.interfaces.IFileUploadService;
import com.dreamaway.api.utils.AppUtil;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Component
public class UserMapper {

    private final RoleRepository roleRepository;
    private final IFileUploadService IFileUploadService;

    public UserMapper(RoleRepository roleRepository, IFileUploadService IFileUploadService) {
        this.roleRepository = roleRepository;
        this.IFileUploadService = IFileUploadService;
    }

    public User toEntity(UserSignUpRequestDto userSignUpRequestDto) {
        if (userSignUpRequestDto == null) return null;
        Set<Role> roles = new HashSet<>();
        Role userRole = roleRepository.findByName(RoleName.ROLE_USER);
        roles.add(userRole);
        Settings settings = Settings.builder()
                .emailNotificationsEnabled(true)
                .smsNotificationsEnabled(false)
                .whatsAppNotificationsEnabled(false)
                .build();
        return User.builder()
                .userName(AppUtil.formattedValue(userSignUpRequestDto.getUserName()))
                .password(AppUtil.formattedValue(userSignUpRequestDto.getPassword()))
                .firstName(AppUtil.formattedValue(userSignUpRequestDto.getFirstName()))
                .lastName(AppUtil.formattedValue(userSignUpRequestDto.getLastName()))
                .roles(roles)
                .settings(settings)
                .build();
    }

    public UserSignUpResponseDto toUserSignUpResponse(User user) {
        if (user == null) return null;
        return UserSignUpResponseDto.builder()
                .id(user.getId())
                .userName(user.getUserName())
                .build();
    }

    public UserLoginResponseDto toUserLoginResponse(User user, String token) {
        if (user == null || token == null) return null;
        String profilePicture = null;
        if(user.getProfilePicture() != null){
            profilePicture = IFileUploadService.getFileUrl(user.getProfilePicture().getFileKey());
        }
        Map<String, Object> userDetailsMap = new HashMap<>();
        userDetailsMap.put("userName", user.getUserName());
        userDetailsMap.put("firstName", user.getFirstName());
        userDetailsMap.put("id", user.getId());
        userDetailsMap.put("userUniqueId", user.getUserUniqueId());
        userDetailsMap.put("profilePicture",profilePicture);
        userDetailsMap.put("roles", user.getRoles().stream().map(Role::getName).toList());
        return UserLoginResponseDto.builder()
                .token(token)
                .userDetails(userDetailsMap).build();
    }

    public UserDetailsResponseDto toUserDetailsResponse(User user) {
        if (user == null) return null;
        String address = (user.getAddress1() == null && user.getAddress2() == null) ?
                null : (
                (user.getAddress1() != null ? user.getAddress1() : "") +
                        (user.getAddress2() != null ? (user.getAddress1() != null ? "," : "") + user.getAddress2() : "")
        );
        return UserDetailsResponseDto.builder()
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .userName(user.getUserName())
                .dateOfBirth(user.getDateOfBirth() != null ? AppUtil.fromEpoch(user.getDateOfBirth()) : null)
                .bio(user.getBio())
                .gender(user.getGender() != null ? user.getGender().getValue() : null)
                .secondaryEmail(user.getSecondaryEmail())
                .mobileNumber(
                        user.getMobileNumber() != null && !user.getMobileNumber().isEmpty()
                                ? user.getCountryCode() + " - " + user.getMobileNumber() :
                                null
                )
                .emergencyContactNumber(
                        user.getEmergencyContactNumber() != null && !user.getEmergencyContactNumber().isEmpty()
                                ? user.getEmergencyContactCountryCode() + " - " + user.getEmergencyContactNumber() :
                                null
                )
                .country(user.getCountry())
                .state(user.getState())
                .city(user.getCity())
                .postalCode(user.getPostalCode())
                .address(address)
                .build();
    }

    public UserGetEditProfileDetailsResponseDto toUserEditProfileDetailsResponseDto(User user) {
        if (user == null) return null;
        return UserGetEditProfileDetailsResponseDto.builder()
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .userName(user.getUserName())
                .dateOfBirth(user.getDateOfBirth() != null ? AppUtil.fromEpoch(user.getDateOfBirth()) : null)
                .bio(user.getBio())
                .gender(user.getGender() != null ? user.getGender().getValue() : null)
                .secondaryEmail(user.getSecondaryEmail())
                .countryCode(user.getCountryCode())
                .mobileNumber(user.getMobileNumber())
                .emergencyContactCountryCode(user.getEmergencyContactCountryCode())
                .emergencyContactNumber(user.getEmergencyContactNumber())
                .country(user.getCountry())
                .state(user.getState())
                .city(user.getCity())
                .postalCode(user.getPostalCode())
                .address1(user.getAddress1())
                .address2(user.getAddress2())
                .build();
    }

}
