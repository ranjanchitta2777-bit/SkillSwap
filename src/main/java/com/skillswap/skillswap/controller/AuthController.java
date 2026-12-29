package com.skillswap.skillswap.controller;

import com.skillswap.skillswap.dto.LoginRequest;
import com.skillswap.skillswap.dto.RegisterRequest;
import com.skillswap.skillswap.entity.User;
import com.skillswap.skillswap.service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")

public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(
            @Valid @RequestBody RegisterRequest request) {

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        userService.registerUser(user);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Registration successful!");
    }
@PostMapping("/login")
public ResponseEntity<User> loginUser(
        @Valid @RequestBody LoginRequest request) {

    User user = userService.loginUser(
            request.getEmail(),
            request.getPassword()
    );

    return ResponseEntity.ok(user);
}
@GetMapping("/profile/{userId}")
public User getUserProfile(@PathVariable Long userId) {
    return userService.getUserById(userId);
}
}