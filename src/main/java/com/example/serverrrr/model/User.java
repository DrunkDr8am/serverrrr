package com.example.serverrrr.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;

@Data
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    private String name;
    private String avatarUrl;
    private String notificationTime;
    private String timezone = "Europe/Moscow";

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "created_at")
    private Long createdAt = Instant.now().toEpochMilli();
}
