package com.dreamaway.api.service.implementations;

import com.dreamaway.api.dto.Request.UpdateNotificationSettingsRequestDto;
import com.dreamaway.api.dto.Request.UserNameRequestDto;
import com.dreamaway.api.dto.Response.GetNotificationSettingsResponseDto;
import com.dreamaway.api.entity.Settings;
import com.dreamaway.api.entity.User;
import com.dreamaway.api.enums.NotificationType;
import com.dreamaway.api.mapper.SettingsMapper;
import com.dreamaway.api.repository.UserRepository;
import com.dreamaway.api.service.interfaces.ISettingsService;
import com.dreamaway.api.utils.AppUtil;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SettingsService implements ISettingsService {

    private final UserRepository userRepository;
    private final SettingsMapper settingsMapper;

    public SettingsService(UserRepository userRepository, SettingsMapper settingsMapper) {
        this.userRepository = userRepository;
        this.settingsMapper = settingsMapper;
    }

    @Override
    public void updateNotificationSettings(UpdateNotificationSettingsRequestDto updateNotificationSettingsRequestDto) {
        User user = userRepository.findByUserName(updateNotificationSettingsRequestDto.getUserName());
        if (user == null) {
            throw new UsernameNotFoundException("Email not found in our records. Please sign up to proceed.");
        }
        Settings settings = user.getSettings();
        settings.setEmailNotificationsEnabled(updateNotificationSettingsRequestDto.getEmailNotificationsEnabled());
        settings.setSmsNotificationsEnabled(updateNotificationSettingsRequestDto.getSmsNotificationsEnabled());
        settings.setWhatsAppNotificationsEnabled(updateNotificationSettingsRequestDto.getWhatsAppNotificationsEnabled());
        user.setSettings(settings);
        userRepository.save(user);
    }

    @Override
    public GetNotificationSettingsResponseDto getNotificationSetting(UserNameRequestDto userNameRequestDto) {
        User user = userRepository.findByUserName(userNameRequestDto.getUserName());
        if (user == null) {
            throw new UsernameNotFoundException("Email not found in our records. Please sign up to proceed.");
        }
        return settingsMapper.getNotificationSettingsResponseDto(user.getSettings());
    }

    @Override
    public List<NotificationType> getUserNotificationPreferences(Boolean onlyEmail) {
        User user = AppUtil.getCurrentLoggedInUser();
        List<NotificationType> enabledNotifications = new ArrayList<>();
        if (user == null || onlyEmail == true) { //For non-user login events like sing up etc... sending only email as preferred notification type
            enabledNotifications.add(NotificationType.EMAIL);
            return enabledNotifications;
        }
        Settings settings = user.getSettings();
        if (Boolean.TRUE.equals(settings.getWhatsAppNotificationsEnabled())) {
            enabledNotifications.add(NotificationType.WHATSAPP);
        }
        if (Boolean.TRUE.equals(settings.getSmsNotificationsEnabled())) {
            enabledNotifications.add(NotificationType.SMS);
        }
        if (Boolean.TRUE.equals(settings.getEmailNotificationsEnabled())) {
            enabledNotifications.add(NotificationType.EMAIL);
        }
        return enabledNotifications;
    }


}
