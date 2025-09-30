package com.dreamaway.api.mapper;

import com.dreamaway.api.dto.Response.GetNotificationSettingsResponseDto;
import com.dreamaway.api.entity.Settings;
import org.springframework.stereotype.Component;

@Component
public class SettingsMapper {

    public GetNotificationSettingsResponseDto getNotificationSettingsResponseDto(Settings settings) {
        if (settings == null) return null;
        return GetNotificationSettingsResponseDto.builder()
                .emailNotificationsEnabled(settings.getEmailNotificationsEnabled())
                .smsNotificationsEnabled(settings.getSmsNotificationsEnabled())
                .whatsAppNotificationsEnabled(settings.getWhatsAppNotificationsEnabled())
                .build();
    }

}
