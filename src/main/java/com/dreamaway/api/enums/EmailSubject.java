package com.dreamaway.api.enums;

import lombok.Getter;

@Getter
public enum EmailSubject {

    WELCOME_ABOARD("Welcome aboard!"),
    RESET_PASSWORD("OTP for Password Reset Request"),
    ADMIN_ACTION_ON_HOTEL_REQUEST("Admin responded to your property request");

    private final String subject;

    EmailSubject(String subject) {
        this.subject = subject;
    }

}
