package com.dreamaway.api.entity;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
@Embeddable
public class UserPasswordOtp {

    private Integer otp;

    private LocalDateTime expiryTime;
    
    private String verificationToken;

    public boolean isExpired() {
        return expiryTime.isBefore(LocalDateTime.now());
    }
}
