package com.portfolio.service.impl;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
// ... other imports
import org.springframework.stereotype.Service;

import com.portfolio.controller.LoginRequest;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    // ... other fields (JwtService, UserRepository, etc.)

    public AuthService(AuthenticationManager authenticationManager /*, ... */) {
        this.authenticationManager = authenticationManager;
    }

    public String login(LoginRequest request) {
        // ⭐ Use the AuthenticationManager here:
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        // If no exception is thrown, authentication succeeded. Proceed to generate JWT.
        // ... return jwtService.generateToken(request.getUsername());
        return "JWT_TOKEN_HERE"; // Placeholder
    }
}