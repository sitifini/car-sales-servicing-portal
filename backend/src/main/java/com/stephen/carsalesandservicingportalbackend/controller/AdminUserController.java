package com.stephen.carsalesandservicingportalbackend.controller;

import com.stephen.carsalesandservicingportalbackend.entity.User;
import com.stephen.carsalesandservicingportalbackend.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

    private final UserService userService;

    public AdminUserController(UserService userService) {
        this.userService = userService;
    }

    @PutMapping("/{userId}/status")
    public User updateUserStatus(
            @PathVariable Long userId,
            @RequestParam String status
    ) {
        return userService.updateUserStatus(userId, status);
    }
}