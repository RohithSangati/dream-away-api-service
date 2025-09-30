package com.dreamaway.api.dto.Response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GetNotificationSettingsResponseDto {

    private Boolean emailNotificationsEnabled;
    private Boolean smsNotificationsEnabled;
    private Boolean whatsAppNotificationsEnabled;

}
