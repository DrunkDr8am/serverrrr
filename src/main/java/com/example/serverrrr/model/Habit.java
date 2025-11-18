package com.example.serverrrr.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "habits")
public class Habit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "category_id")
    private Integer categoryId;

    private String title;
    private String description;
    private String targetFrequency = "daily";
    private Integer targetCount = 1;
    private String color = "#6200EE";
    private String icon;
    private String customDays;

    @Column(name = "is_active")
    private Boolean isActive = false;

    @Column(name = "start_date")
    private Long startDate;

    @Column(name = "end_date")
    private Long endDate;

    @Column(name = "created_at")
    private Long createdAt;
}
