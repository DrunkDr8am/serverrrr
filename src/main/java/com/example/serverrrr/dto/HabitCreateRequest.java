package com.example.serverrrr.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HabitCreateRequest {
    private Integer userId;
    private Integer categoryId;
    private String title;
    private String description;
    private String targetFrequency = "daily";
    private Integer targetCount = 1;
    private String color = "#6200EE";
}
