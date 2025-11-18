package com.example.serverrrr.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "habit_completions")
public class HabitCompletion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "habit_id")
    private Integer habitId;

    @Column(name = "completion_date")
    private Long completionDate;

    @Column(name = "completed_at")
    private Long completedAt;

    private String notes;
    private Integer rating;
}
