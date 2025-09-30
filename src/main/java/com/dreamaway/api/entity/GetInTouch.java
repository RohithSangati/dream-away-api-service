package com.dreamaway.api.entity;

import com.dreamaway.api.utils.AppUtil;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GetInTouch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Size(min = 1, max = 100)
    private String firstName;

    @Column(nullable = false)
    @Size(min = 1, max = 100)
    private String lastName;

    @Email(message = "Email should be valid")
    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    @Size(min = 1, max = 100)
    private String subject;

    @Column(nullable = false)
    @Size(min = 1, max = 500)
    private String message;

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
