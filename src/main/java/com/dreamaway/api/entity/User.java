package com.dreamaway.api.entity;


import com.dreamaway.api.enums.Gender;
import com.dreamaway.api.utils.AppUtil;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, updatable = false)
    private String userUniqueId;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(unique = true, nullable = false)
    @Email(message = "Username should be valid email")
    private String userName;

    private String password;

    private Long dateOfBirth;

    @Size(max = 200, message = "Bio should not exceed 200 characters")
    private String bio;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Email(message = "Secondary Email should be valid")
    private String secondaryEmail;

    private String countryCode;

    @Column(unique = true)
    private String mobileNumber;

    private String emergencyContactCountryCode;

    private String emergencyContactNumber;

    private String country;

    private String state;

    private String city;

    @Pattern(
            regexp = "^$|^[0-9]{5,6}$",
            message = "Postal code should be exactly 5 or 6 digits"
    )
    private String postalCode;

    @Size(max = 100, message = "Address1 should not exceed 100 characters")
    private String address1;

    @Size(max = 100, message = "Address2 should not exceed 100 characters")
    private String address2;

    @Column(nullable = false)
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "users_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles;

    @Valid
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "otp", column = @Column(name = "reset_password_otp")),
            @AttributeOverride(name = "expiryTime", column = @Column(name = "reset_password_expiry_time")),
            @AttributeOverride(name = "verificationToken", column = @Column(name = "reset_verification_token"))
    })
    private UserPasswordOtp userPasswordOtp;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "settings_id", referencedColumnName = "id")
    private Settings settings;

    @OneToOne(
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL
    )
    @JoinColumn(name = "profile_picture_id", referencedColumnName = "id")
    private File profilePicture;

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
        this.userUniqueId = AppUtil.generateUniqueId();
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