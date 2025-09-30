package com.dreamaway.api.service.interfaces;

import com.dreamaway.api.dto.Request.UpdateNotificationSettingsRequestDto;
import com.dreamaway.api.dto.Request.UserNameRequestDto;
import com.dreamaway.api.dto.Response.GetNotificationSettingsResponseDto;
import com.dreamaway.api.enums.NotificationType;

import java.util.List;

public interface ISettingsService {

    public void updateNotificationSettings(UpdateNotificationSettingsRequestDto updateNotificationSettingsRequestDto);

    public GetNotificationSettingsResponseDto getNotificationSetting(UserNameRequestDto userNameRequestDto);

    public List<NotificationType> getUserNotificationPreferences(Boolean onlyEmail);

}
