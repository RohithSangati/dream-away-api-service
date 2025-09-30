package com.dreamaway.api.enums;

import lombok.Getter;

@Getter
public enum Gender {

    MALE("MALE"),
    FEMALE("FEMALE"),
    OTHER("OTHER");

    private final String value;

    Gender(String value) {
        this.value = value;
    }

    public static Gender fromValue(String gender) {
        for (Gender g : Gender.values()) {
            if (g.getValue().equalsIgnoreCase(gender)) {
                return g;
            }
        }
        throw new IllegalArgumentException("Invalid gender: " + gender);
    }

}