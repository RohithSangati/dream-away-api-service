package com.dreamaway.api.factory;

import com.dreamaway.api.enums.NotificationType;
import com.dreamaway.api.service.interfaces.INotificationService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class NotificationFactory {

    private final Map<NotificationType, INotificationService> notificationServicesMap;

    public NotificationFactory(List<INotificationService> notificationServices) {
        notificationServicesMap = new HashMap<NotificationType, INotificationService>();
        for (INotificationService notificationService : notificationServices) {
            notificationServicesMap.put(notificationService.getNotificationType(), notificationService);
        }
    }

    public INotificationService getNotificationService(NotificationType notificationType) {
        INotificationService notificationService = notificationServicesMap.get(notificationType);
        if (notificationService == null) {
            throw new IllegalArgumentException("No service found for notification type: " + notificationType);
        }
        return notificationService;
    }

}
