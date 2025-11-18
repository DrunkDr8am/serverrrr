package com.example.serverrrr.controller;

import com.example.serverrrr.dto.HabitCreateRequest;
import com.example.serverrrr.dto.HabitDto;
import com.example.serverrrr.dto.CompletionRequest;
import com.example.serverrrr.model.Habit;
import com.example.serverrrr.model.HabitCompletion;
import com.example.serverrrr.repository.HabitRepository;
import com.example.serverrrr.repository.HabitCompletionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api")
public class HabitController {

    private final HabitRepository habitRepository;
    private final HabitCompletionRepository completionRepository;

    public HabitController(HabitRepository habitRepository, HabitCompletionRepository completionRepository) {
        this.habitRepository = habitRepository;
        this.completionRepository = completionRepository;
    }

    @GetMapping("habits/{userId}")
    public List<HabitDto> getHabits(@PathVariable Integer userId) {
        return habitRepository.findByUserId(userId)
                .stream()
                .map(h -> new HabitDto(
                        h.getId(), h.getUserId(), h.getCategoryId(),
                        h.getTitle(), h.getDescription(), h.getTargetFrequency(),
                        h.getTargetCount(), h.getColor(), h.getIcon(),
                        h.getCustomDays(), h.getIsActive(),
                        h.getStartDate(), h.getEndDate(), h.getCreatedAt()
                ))
                .collect(Collectors.toList());
    }

    @PostMapping("habit")
    public HabitDto createHabit(@RequestBody HabitCreateRequest request) {
        Habit h = new Habit();
        h.setUserId(request.getUserId());
        h.setCategoryId(request.getCategoryId());
        h.setTitle(request.getTitle());
        h.setDescription(request.getDescription());
        h.setTargetFrequency(request.getTargetFrequency());
        h.setTargetCount(request.getTargetCount());
        h.setColor(request.getColor());
        h.setCreatedAt(Instant.now().toEpochMilli());
        habitRepository.save(h);

        return new HabitDto(
                h.getId(), h.getUserId(), h.getCategoryId(),
                h.getTitle(), h.getDescription(), h.getTargetFrequency(),
                h.getTargetCount(), h.getColor(), h.getIcon(),
                h.getCustomDays(), h.getIsActive(),
                h.getStartDate(), h.getEndDate(), h.getCreatedAt()
        );
    }

    @PostMapping("habit/{habitId}/complete")
    public ResponseEntity<Void> completeHabit(@PathVariable Integer habitId,
                                              @RequestBody CompletionRequest request) {
        HabitCompletion c = new HabitCompletion();
        c.setHabitId(habitId);
        c.setCompletionDate(request.getDate());
        c.setCompletedAt(Instant.now().toEpochMilli());
        completionRepository.save(c);
        return ResponseEntity.ok().build();
    }

    @GetMapping("habit/{habitId}/completed/{date}")
    public Map<String, Boolean> isHabitCompleted(@PathVariable Integer habitId,
                                                 @PathVariable Long date) {
        return Map.of("completed",
                completionRepository.findByHabitIdAndCompletionDate(habitId, date).isPresent());
    }

    // Новый эндпоинт: снятие выполнения
    @PostMapping("habit/{habitId}/changeComplete")
    public ResponseEntity<Void> changeComplete(@PathVariable Integer habitId,
                                                @RequestBody CompletionRequest request) {
        System.out.println("@@@@@@@@@@@@@");
        System.out.println(habitId);
        habitRepository.findById(habitId).ifPresent(h -> {
            // Переключаем состояние активности
            h.setIsActive(!h.getIsActive());
            habitRepository.save(h);
        });

        return ResponseEntity.ok().build();
    }


    // Новый эндпоинт: удаление привычки
    @DeleteMapping("habit/{habitId}")
    public ResponseEntity<Void> deleteHabit(@PathVariable Integer habitId) {
        // Удаляем все отметки выполнения привычки
        completionRepository.findAllByHabitId(habitId)
                .forEach(completionRepository::delete);

        // Удаляем саму привычку
        habitRepository.findById(habitId).ifPresent(habitRepository::delete);

        return ResponseEntity.ok().build();
    }
}

