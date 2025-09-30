package com.dreamaway.api.listener;

import com.dreamaway.api.entity.User;
import com.dreamaway.api.enums.EmailSubject;
import com.dreamaway.api.event.ResetPasswordEvent;
import com.dreamaway.api.service.implementations.NotificationDispatcher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ResetPasswordEventListener {

    private final NotificationDispatcher notificationDispatcher;

    public ResetPasswordEventListener(NotificationDispatcher notificationDispatcher) {
        this.notificationDispatcher = notificationDispatcher;
    }

    @EventListener
    public void handleResetPassword(ResetPasswordEvent resetPasswordEvent) {
        User user = resetPasswordEvent.getUser();
        Map<String, Object> variables = Map.of(
                "resetPasswordOtp", user.getUserPasswordOtp().getOtp(),
                "firstName", user.getFirstName()
        );
        notificationDispatcher.dispatchAsPerUserPreference(user.getUserName(), EmailSubject.RESET_PASSWORD.getSubject(), "reset-password", variables,false);
    }

}