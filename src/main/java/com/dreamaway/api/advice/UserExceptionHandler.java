package com.dreamaway.api.advice;

import com.dreamaway.api.enums.ApiResponseCustomCode;
import com.dreamaway.api.exception.InvalidOtpException;
import com.dreamaway.api.exception.UserAlreadyExistsException;
import com.dreamaway.api.utils.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@Order(Ordered.HIGHEST_PRECEDENCE)
@RestControllerAdvice
public class UserExceptionHandler {

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<Void>> handleUserAlreadyExists(UserAlreadyExistsException e) {
        log.error("handleUserAlreadyExists - {}", e.getMessage());
        ApiResponse<Void> apiResponse = ApiResponse
                .error(e.getMessage(), ApiResponseCustomCode.USER_ALREADY_EXISTS, null);
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(apiResponse);
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleUsernameNotFoundException(UsernameNotFoundException e) {
        log.error("handleUsernameNotFoundException - {}", e.getMessage());
        ApiResponse<Void> apiResponse = ApiResponse
                .error(e.getMessage(), ApiResponseCustomCode.NOT_FOUND, null);
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(apiResponse);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiResponse<Void>> handleBadCredentialsException(BadCredentialsException e) {
        log.error("handleBadCredentialsException - {}", e.getMessage());
        ApiResponse<Void> apiResponse = ApiResponse.error("Invalid credentials!", ApiResponseCustomCode.INVALID_CREDENTIALS, null);
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(apiResponse);
    }

    @ExceptionHandler(InvalidOtpException.class)
    public ResponseEntity<ApiResponse<Void>> handleInvalidOtpException(InvalidOtpException e) {
        log.error("handleInvalidOtpException - {}", e.getMessage());
        ApiResponse<Void> apiResponse = ApiResponse
                .error(e.getMessage(), ApiResponseCustomCode.INVALID_OTP, null);
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(apiResponse);
    }
}
