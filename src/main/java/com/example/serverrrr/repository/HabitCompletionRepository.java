package com.example.serverrrr.repository;

import com.example.serverrrr.model.HabitCompletion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HabitCompletionRepository extends JpaRepository<HabitCompletion, Integer> {
    Optional<HabitCompletion> findByHabitIdAndCompletionDate(Integer habitId, Long completionDate);
    List<HabitCompletion> findAllByHabitId(Integer habitId);
}
