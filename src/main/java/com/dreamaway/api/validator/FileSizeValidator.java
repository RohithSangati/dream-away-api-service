package com.dreamaway.api.validator;

import com.dreamaway.api.annotation.ValidFileSize;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


public class FileSizeValidator implements ConstraintValidator<ValidFileSize, Object> {

    private long maxSize;

    @Override
    public void initialize(ValidFileSize constraintAnnotation) {
        this.maxSize = constraintAnnotation.maxSize();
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
        return file.getSize() < maxSize;
    }

}
