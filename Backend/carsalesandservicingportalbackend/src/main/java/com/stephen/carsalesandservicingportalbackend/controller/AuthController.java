package com.stephen.carsalesandservicingportalbackend.controller;

import com.stephen.carsalesandservicingportalbackend.dto.AuthResponse;
import com.stephen.carsalesandservicingportalbackend.dto.LoginRequest;
import com.stephen.carsalesandservicingportalbackend.dto.RegisterRequest;
import com.stephen.carsalesandservicingportalbackend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        String token = authService.register(request);

        if (token == null) {
            return new AuthResponse("Email already registered", null);
        }

        return new AuthResponse("User registered successfully", token);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        String token = authService.login(request);

        if (token == null) {
            return new AuthResponse("Invalid email or password", null);
        }

        return new AuthResponse("Login successful", token);
    }
}