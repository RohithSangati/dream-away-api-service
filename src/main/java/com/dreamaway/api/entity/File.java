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
@Table(name = "files")
public class File {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;
    
    private String fileType;

    private Long fileSize;

    private String fileKey;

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
