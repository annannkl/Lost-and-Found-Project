package com.example.lostandfound.controller;

import com.example.lostandfound.dto.RegisterRequest;
import com.example.lostandfound.model.Role;
import com.example.lostandfound.model.User;
import com.example.lostandfound.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(request.getPassword())
                .role(Role.ROLE_MEMBER)
                .build();

        userService.registerUser(user);
        return ResponseEntity.ok("User registered successfully");
    }
}
