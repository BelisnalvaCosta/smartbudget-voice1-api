package com.smartbudget.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;
import java.time.LocalDateTime;
import java.util.UUID;
@Getter
@Setter
@MappedSuperclass
public abstract class BaseEntity {
    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(nullable=false, updatable=false)
    private UUID id;

    @Column(nullable=false, updatable=false)
    private LocalDateTime createdAt;

    @Column(nullable=false)
    private LocalDateTime updatedAt;
    @PrePersist
    void onCreate(){
        var now=LocalDateTime.now();
        createdAt=now;
        updatedAt=now;
    }

    @PreUpdate void onUpdate(){
        updatedAt=LocalDateTime.now();
    }
}