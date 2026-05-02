package com.stephen.carsalesandservicingportalbackend.service;

import com.stephen.carsalesandservicingportalbackend.dto.LoginRequest;
import com.stephen.carsalesandservicingportalbackend.dto.RegisterRequest;
import com.stephen.carsalesandservicingportalbackend.entity.User;
import com.stephen.carsalesandservicingportalbackend.repository.UserRepository;
import com.stephen.carsalesandservicingportalbackend.security.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private JwtService jwtService;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;

    @Test
    void register_shouldReturnToken_whenEmailDoesNotExist() {
        RegisterRequest request = new RegisterRequest();
        request.setUserEmail("test@example.com");
        request.setUserPassword("password123");

        when(userRepository.existsByUserEmail("test@example.com")).thenReturn(false);
        when(passwordEncoder.encode("password123")).thenReturn("hashedPassword");
        when(jwtService.generateToken(any(User.class))).thenReturn("jwt-token");

        String result = authService.register(request);

        assertEquals("jwt-token", result);
        verify(userRepository).save(any(User.class));
    }

    @Test
    void register_shouldReturnNull_whenEmailAlreadyExists() {
        RegisterRequest request = new RegisterRequest();
        request.setUserEmail("test@example.com");
        request.setUserPassword("password123");

        when(userRepository.existsByUserEmail("test@example.com")).thenReturn(true);

        String result = authService.register(request);

        assertNull(result);
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void login_shouldReturnToken_whenCredentialsAreValid() {
        LoginRequest request = new LoginRequest();
        request.setUserEmail("test@example.com");
        request.setUserPassword("password123");

        User user = new User();
        user.setUserEmail("test@example.com");
        user.setUserPassword("hashedPassword");

        when(userRepository.findByUserEmail("test@example.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("password123", "hashedPassword")).thenReturn(true);
        when(jwtService.generateToken(user)).thenReturn("jwt-token");

        String result = authService.login(request);

        assertEquals("jwt-token", result);
    }

    @Test
    void login_shouldReturnNull_whenPasswordIsInvalid() {
        LoginRequest request = new LoginRequest();
        request.setUserEmail("test@example.com");
        request.setUserPassword("wrongPassword");

        User user = new User();
        user.setUserEmail("test@example.com");
        user.setUserPassword("hashedPassword");

        when(userRepository.findByUserEmail("test@example.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrongPassword", "hashedPassword")).thenReturn(false);

        String result = authService.login(request);

        assertNull(result);
    }
}