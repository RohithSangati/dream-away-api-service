package com.dreamaway.api.entity;

import com.dreamaway.api.utils.AppUtil;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "user_settings")
public class Settings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "email_notifications_enabled", nullable = false)
    private Boolean emailNotificationsEnabled;

    @Column(name = "sms_notifications_enabled", nullable = false)
    private Boolean smsNotificationsEnabled;

    @Column(name = "whatsapp_notifications_enabled", nullable = false)
    private Boolean whatsAppNotificationsEnabled;

    @Column(nullable = false, updatable = false)
    private Long createdOn;

    @Column(nullable = false)
    private Long updatedOn;

    @Column(nullable = false, updatable = false)
    private String createdBy;

    @Column(nullable = false)
    private String updatedBy;

    @PrePersist
    public void prePersist() {
        long currentTime = System.currentTimeMillis();
        this.createdOn = currentTime;
        this.updatedOn = currentTime;
        String currentUserId = AppUtil.getCurrentLoggedInUserId();
        this.createdBy = currentUserId;
        this.updatedBy = currentUserId;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedOn = System.currentTimeMillis();
        this.updatedBy = AppUtil.getCurrentLoggedInUserId();
    }

}
