package com.stephen.carsalesandservicingportalbackend.service;

import com.stephen.carsalesandservicingportalbackend.dto.LoginRequest;
import com.stephen.carsalesandservicingportalbackend.dto.RegisterRequest;
import com.stephen.carsalesandservicingportalbackend.entity.User;
import com.stephen.carsalesandservicingportalbackend.repository.UserRepository;
import com.stephen.carsalesandservicingportalbackend.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            UserRepository userRepository,
            JwtService jwtService,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    public String register(RegisterRequest request) {

        if (userRepository.existsByUserEmail(request.getUserEmail())) {
            return null;
        }

        User user = new User();

        user.setUserEmail(request.getUserEmail());

        user.setUserPassword(
                passwordEncoder.encode(request.getUserPassword())
        );

        user.setAcctStatus("ACTIVE");

        userRepository.save(user);

        return jwtService.generateToken(user);
    }

    public String login(LoginRequest request) {

        User user = userRepository.findByUserEmail(
                request.getUserEmail()
        ).orElse(null);

        if (user == null) {
            return null;
        }

        if (!"ACTIVE".equalsIgnoreCase(user.getAcctStatus())) {
            throw new IllegalArgumentException("User inactive");
        }

        if (!passwordEncoder.matches(
                request.getUserPassword(),
                user.getUserPassword()
        )) {
            return null;
        }

        return jwtService.generateToken(user);
    }
}