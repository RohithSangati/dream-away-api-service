package com.dreamaway.api.annotation;

import java.lang.annotation.*;

@Documented
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidPhoneNumbers {
    ValidPhoneNumber[] value();
}
