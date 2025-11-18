package com.example.serverrrr.controller;

import com.example.serverrrr.dto.LoginRequest;
import com.example.serverrrr.dto.RegisterRequest;
import com.example.serverrrr.dto.UserResponse;
import com.example.serverrrr.model.User;
import com.example.serverrrr.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("api/auth")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(@RequestBody LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail());
        if (user != null && user.getPasswordHash().equals(request.getPassword())) {
            System.out.println(ResponseEntity.ok(new UserResponse(user.getId(), user.getName(), user.getEmail())));
            return ResponseEntity.ok(new UserResponse(user.getId(), user.getName(), user.getEmail()));
        }
        return ResponseEntity.status(401).build();
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody RegisterRequest request) {
        User user = new User();
        user.setEmail(request.getEmail());
        user.setName(request.getName());
        user.setPasswordHash(request.getPassword());
        user.setCreatedAt(Instant.now().toEpochMilli());
        userRepository.save(user);
        return ResponseEntity.ok(new UserResponse(user.getId(), user.getName(), user.getEmail()));
    }
}
