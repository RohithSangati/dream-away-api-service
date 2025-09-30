package com.dreamaway.api.listener;


import com.dreamaway.api.entity.User;
import com.dreamaway.api.enums.EmailSubject;
import com.dreamaway.api.event.UserSignUpEvent;
import com.dreamaway.api.service.implementations.NotificationDispatcher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class UserSignUpEventListener {

    private final NotificationDispatcher notificationDispatcher;

    public UserSignUpEventListener(NotificationDispatcher notificationDispatcher) {
        this.notificationDispatcher = notificationDispatcher;
    }

    @EventListener
    public void handleSignUp(UserSignUpEvent userSignUpEvent) {
        User user = userSignUpEvent.getUser();
        Map<String, Object> map = new HashMap<>();
        map.put("userName", user.getFirstName());
        notificationDispatcher.dispatchAsPerUserPreference(user.getUserName(), EmailSubject.WELCOME_ABOARD.getSubject(), "welcome-email", map,false);
    }

}
