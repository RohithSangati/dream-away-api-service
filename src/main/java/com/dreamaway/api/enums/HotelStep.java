package com.dreamaway.api.enums;

import lombok.Getter;

@Getter
public enum HotelStep {
    STEP_1(1),
    STEP_2(2),
    STEP_3(3),
    STEP_4(4),
    STEP_5(5),
    STEP_6(6),
    STEP_7(7);

    private final int value;

    HotelStep(int value) {
        this.value = value;
    }

}
