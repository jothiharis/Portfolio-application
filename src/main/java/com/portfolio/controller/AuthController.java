package com.portfolio.controller;

import com.portfolio.model.User;
import com.portfolio.service.AuthService;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        // Validate username/password
        // Generate JWT token
        Map<String, String> token = new HashMap<>();
        token.put("token", "YOUR_GENERATED_JWT_TOKEN_HERE");
        return ResponseEntity.ok(token);
    }
}

