package com.example.serverrrr.repository;

import com.example.serverrrr.model.Habit;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HabitRepository extends JpaRepository<Habit, Integer> {
    List<Habit> findByUserId(Integer userId);
}
