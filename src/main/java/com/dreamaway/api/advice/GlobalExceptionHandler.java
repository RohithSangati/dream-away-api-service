package com.dreamaway.api.advice;

import com.dreamaway.api.enums.ApiResponseCustomCode;
import com.dreamaway.api.exception.BindingResultException;
import com.dreamaway.api.utils.ApiResponse;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGlobalException(Exception e) {
        e.printStackTrace();
        log.error("handleGlobalException - {}", e.getMessage());
        ApiResponse<Void> apiResponse = ApiResponse
                .error(e.getMessage(), ApiResponseCustomCode.SOMETHING_WENT_WRONG, null);
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(apiResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<List<HashMap<String, String>>>> handleDtoValidationException(MethodArgumentNotValidException e) {
        log.error("handleDtoValidationException - {}", e.getMessage());
        return sendFieldErrors(e.getFieldErrors());
    }

    @ExceptionHandler(BindingResultException.class)
    public ResponseEntity<ApiResponse<List<HashMap<String, String>>>> handleBindingResultException(BindingResultException e) {
        log.error("handleBindingResultException - {}", e.getMessage());
        return sendFieldErrors(e.getBindingResult().getFieldErrors());
    }

    private ResponseEntity<ApiResponse<List<HashMap<String, String>>>> sendFieldErrors(List<FieldError> fieldErrors) {
        List<HashMap<String, String>> fieldErrorsList = fieldErrors.stream()
                .map(error -> {
                    HashMap<String, String> fieldError = new HashMap<>();
                    fieldError.put("field", error.getField());
                    fieldError.put("message", error.getDefaultMessage());
                    return fieldError;
                }).collect(Collectors.toList());
        ApiResponse<List<HashMap<String, String>>> apiResponse = ApiResponse
                .error("Almost there! Just fix the errors and try again.", ApiResponseCustomCode.VALIDATION_FAILED, fieldErrorsList);
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(apiResponse);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiResponse<List<HashMap<String, String>>>> handleConstraintViolation(ConstraintViolationException e) {
        log.error("handleConstraintViolation - {}", e.getMessage());
        List<HashMap<String, String>> fieldErrors = e.getConstraintViolations().stream()
                .map(error -> {
                    HashMap<String, String> fieldError = new HashMap<>();
                    fieldError.put("field", error.getPropertyPath().toString());
                    fieldError.put("message", error.getMessage());
                    return fieldError;
                }).collect(Collectors.toList());

        ApiResponse<List<HashMap<String, String>>> apiResponse = ApiResponse
                .error("Database constraint violated! ", ApiResponseCustomCode.VALIDATION_FAILED, fieldErrors);
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(apiResponse);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Void>> handleDataIntegrityViolation(DataIntegrityViolationException e) {
        log.error("handleDataIntegrityViolation", e);
        String message = "Database constraint violated - " + e.getMostSpecificCause().getMessage();
        ApiResponse<Void> apiResponse = ApiResponse
                .error(message, ApiResponseCustomCode.SOMETHING_WENT_WRONG, null);
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(apiResponse);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Void>> handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {
        log.error("handleHttpMessageNotReadableException", e);
        String message = "Invalid data provided. Please check and try again.";
        ApiResponse<Void> apiResponse = ApiResponse
                .error(message, ApiResponseCustomCode.INVALID_FORMAT, null);
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(apiResponse);
    }

}