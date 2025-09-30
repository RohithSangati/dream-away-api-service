package com.dreamaway.api.service.implementations;

import com.dreamaway.api.enums.NotificationType;
import com.dreamaway.api.factory.NotificationFactory;
import com.dreamaway.api.service.interfaces.INotificationService;
import com.dreamaway.api.service.interfaces.ISettingsService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class NotificationDispatcher {

    private final ISettingsService settingsService;
    private final NotificationFactory notificationFactory;

    public NotificationDispatcher(ISettingsService settingsService, NotificationFactory notificationFactory) {
        this.settingsService = settingsService;
        this.notificationFactory = notificationFactory;
    }

    public void dispatchAsPerUserPreference(String to, String subject, String templateName, Map<String, Object> variables,Boolean onlyEmail) {
        List<NotificationType> userNotificationPreferences = settingsService.getUserNotificationPreferences(onlyEmail);
        for (NotificationType userNotificationPreference : userNotificationPreferences) {
            INotificationService notificationService = notificationFactory.getNotificationService(userNotificationPreference);
            notificationService.sendNotification(to, subject, templateName, variables);
        }
    }

}
