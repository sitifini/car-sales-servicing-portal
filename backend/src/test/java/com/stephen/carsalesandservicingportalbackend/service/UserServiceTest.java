package com.stephen.carsalesandservicingportalbackend.service;

import com.stephen.carsalesandservicingportalbackend.entity.User;
import com.stephen.carsalesandservicingportalbackend.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void updateUserStatus_shouldUpdateStatus_whenValid() {
        User user = new User();
        user.setUserId(1L);
        user.setAcctStatus("ACTIVE");

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        User result = userService.updateUserStatus(1L, "INACTIVE");

        assertEquals("INACTIVE", result.getAcctStatus());
        verify(userRepository).save(user);
    }

    @Test
    void updateUserStatus_shouldThrowException_whenInvalidStatus() {
        assertThrows(IllegalArgumentException.class, () ->
                userService.updateUserStatus(1L, "BLOCKED")
        );

        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void updateUserStatus_shouldThrowException_whenUserNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () ->
                userService.updateUserStatus(1L, "ACTIVE")
        );
    }
}