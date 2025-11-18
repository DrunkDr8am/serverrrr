package com.example.serverrrr.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HabitDto {
    private Integer id;
    private Integer userId;
    private Integer categoryId;
    private String title;
    private String description;
    private String targetFrequency;
    private Integer targetCount;
    private String color;
    private String icon;
    private String customDays;
    private Boolean isActive;
    private Long startDate;
    private Long endDate;
    private Long createdAt;
}