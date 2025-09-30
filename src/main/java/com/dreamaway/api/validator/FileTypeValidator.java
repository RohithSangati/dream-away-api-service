package com.dreamaway.api.validator;

import com.dreamaway.api.annotation.ValidFileType;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.List;

public class FileTypeValidator implements ConstraintValidator<ValidFileType, Object> {

    private String[] allowedFileTypes;

    @Override
    public void initialize(ValidFileType constraintAnnotation) {
        this.allowedFileTypes = constraintAnnotation.allowed();
    }

    public boolean isValid(Object value, ConstraintValidatorContext context) {
        if (value instanceof MultipartFile) {
            return validateFile((MultipartFile) value);
        }
        if (value instanceof List) {
            return ((List<?>) value).stream()
                    .filter(f -> f instanceof MultipartFile)
                    .map(f -> (MultipartFile) f)
                    .allMatch(this::validateFile);
        }
        return true;
    }

    public boolean validateFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return false;
        }
        return Arrays.asList(allowedFileTypes).contains(file.getContentType());
    }

}
