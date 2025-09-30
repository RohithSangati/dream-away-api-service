package com.dreamaway.api.service.interfaces;

import com.dreamaway.api.enums.NotificationType;

import java.util.Map;

public interface INotificationService {

    public NotificationType getNotificationType();

    public void sendNotification(String to, String subject, String templateName, Map<String, Object> variables);

}
