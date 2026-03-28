package com.example.auth.service;

import com.example.auth.entity.Role;
import com.example.auth.entity.User;
import com.example.auth.repository.UserRepository;
import com.example.auth.security.JwtUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository repository;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository repository, JwtUtil jwtUtil) {
        this.repository = repository;
        this.jwtUtil = jwtUtil;
    }
    public String login(String username, String password) {

        User user = repository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        // 🔥 GENERATE JWT TOKEN
        return jwtUtil.generateToken(user.getUsername(), user.getRole().name());
    }
    
    public User signup(String username, String password, String role) {

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(Role.valueOf(role.toUpperCase()));
        System.out.println("Signup called for: " + username);
        return repository.save(user);
    }
}