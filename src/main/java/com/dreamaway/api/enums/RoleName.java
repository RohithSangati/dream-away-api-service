package com.dreamaway.api.enums;

public enum RoleName {
    ROLE_USER,
    ROLE_HOTEL_ADMIN,
    ROLE_ADMIN;

    public String asRole() {
        return this.toString().replace("ROLE_", "");
    }
}
