package com.dreamaway.api.annotation;

import com.dreamaway.api.validator.PhoneNumberValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Constraint(validatedBy = PhoneNumberValidator.class)
@Repeatable(ValidPhoneNumbers.class)
public @interface ValidPhoneNumber {
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

    String message() default "Invalid mobile number for the given country code";
    String countryCodeField();
    String phoneNumberField();
}
