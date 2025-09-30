package com.dreamaway.api.validator;

import com.dreamaway.api.annotation.ValidPhoneNumber;
import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.lang.reflect.Field;

public class PhoneNumberValidator implements ConstraintValidator<ValidPhoneNumber, Object> {

    private String countryCodeField;
    private String phoneNumberField;
    private final PhoneNumberUtil phoneUtil = PhoneNumberUtil.getInstance();

    @Override
    public void initialize(ValidPhoneNumber constraintAnnotation) {
        this.countryCodeField = constraintAnnotation.countryCodeField();
        this.phoneNumberField = constraintAnnotation.phoneNumberField();
    }

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        try {
            Class<?> clazz = value.getClass();
            Field ccField = clazz.getDeclaredField(countryCodeField);
            Field phoneField = clazz.getDeclaredField(phoneNumberField);
            ccField.setAccessible(true);
            phoneField.setAccessible(true);
            Object ccObj = ccField.get(value);
            Object phoneObj = phoneField.get(value);
            String countryCode = ccObj == null ? null : ccObj.toString().trim();
            String phoneNumber = phoneObj == null ? null : phoneObj.toString().trim();

            if (phoneNumber == null || phoneNumber.isEmpty()) {
                return true;
            }

            if (countryCode == null || countryCode.isEmpty()) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Country code is required when phone number is provided")
                        .addPropertyNode(countryCodeField) // attach to phoneNumber field
                        .addConstraintViolation();
                return false;
            }

            String full = countryCode + phoneNumber;
            try {
                Phonenumber.PhoneNumber parsed = phoneUtil.parse(full, null);
                context.disableDefaultConstraintViolation();
                boolean valid = phoneUtil.isValidNumber(parsed);
                if (!valid) {
                    context.buildConstraintViolationWithTemplate("Mobile number is invalid for the selected country code")
                            .addPropertyNode(phoneNumberField)
                            .addConstraintViolation();
                }
                return valid;
            } catch (NumberParseException e) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Invalid phone number format")
                        .addPropertyNode(phoneNumberField)
                        .addConstraintViolation();
                return false;
            }

        } catch (Exception e) {
            return false;
        }
    }
}
