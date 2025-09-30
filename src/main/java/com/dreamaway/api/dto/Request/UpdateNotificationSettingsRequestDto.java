package com.dreamaway.api.dto.Request;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UpdateNotificationSettingsRequestDto {

    @NotNull(message = "User name should not be blank")
    private String userName;

    @NotNull(message = "Enable Email Notifications should not be blank")
    private Boolean emailNotificationsEnabled;

    @NotNull(message = "Enable Sms Notifications should not be blank")
    private Boolean smsNotificationsEnabled;

    @NotNull(message = "Enable WhatsApp Notifications should not be blank")
    private Boolean whatsAppNotificationsEnabled;


}
