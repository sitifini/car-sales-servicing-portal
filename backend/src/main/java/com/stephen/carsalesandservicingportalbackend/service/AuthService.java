package com.stephen.carsalesandservicingportalbackend.service;

import com.stephen.carsalesandservicingportalbackend.dto.LoginRequest;
import com.stephen.carsalesandservicingportalbackend.dto.RegisterRequest;
import com.stephen.carsalesandservicingportalbackend.entity.User;
import com.stephen.carsalesandservicingportalbackend.repository.UserRepository;
import com.stephen.carsalesandservicingportalbackend.security.JwtService;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public String register(RegisterRequest request) {
        if (userRepository.existsByUserEmail(request.getUserEmail())) {
            return null;
        }

        User user = new User();
        user.setUserEmail(request.getUserEmail());
        user.setUserPassword(request.getUserPassword());
        user.setAcctStatus("ACTIVE");

        userRepository.save(user);

        return jwtService.generateToken(user.getUserEmail());
    }

    public String login(LoginRequest request) {
        User user = userRepository.findByUserEmail(request.getUserEmail())
                .orElse(null);

        if (user == null) {
            return null;
        }

        if (!user.getUserPassword().equals(request.getUserPassword())) {
            return null;
        }

        return jwtService.generateToken(user.getUserEmail());
    }
}