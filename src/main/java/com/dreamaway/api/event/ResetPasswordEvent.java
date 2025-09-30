package com.dreamaway.api.event;

import com.dreamaway.api.entity.User;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class ResetPasswordEvent extends ApplicationEvent {

    private final User user;

    public ResetPasswordEvent(Object source, User user) {
        super(source);
        this.user = user;
    }

}
