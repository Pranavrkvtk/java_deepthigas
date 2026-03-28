package com.example.auth.controller;

import com.example.auth.entity.User;
import com.example.auth.service.AuthService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    // ✅ Constructor injection
    public AuthController(AuthService service) {
        this.service = service;
    }

    // 🔐 LOGIN
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> request) {

        String token = service.login(
                request.get("username"),
                request.get("password")
        );

        return Map.of("token", token);
    }

    // 🔥 SIGNUP (FIXED)
    @PostMapping("/signup")
    public User signup(@RequestBody Map<String, String> request) {

        return service.signup(
                request.get("username"),
                request.get("password"),
                request.get("role")
                
        );
    }
}