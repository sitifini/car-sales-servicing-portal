package com.stephen.carsalesandservicingportalbackend.service;

import com.stephen.carsalesandservicingportalbackend.entity.Booking;
import com.stephen.carsalesandservicingportalbackend.entity.Notification;
import com.stephen.carsalesandservicingportalbackend.repository.NotificationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @Mock
    private NotificationRepository notificationRepository;

    @InjectMocks
    private NotificationService notificationService;

    @Test
    void createNotification_shouldSaveNotification() {
        Booking booking = new Booking();

        notificationService.createNotification(booking, "EMAIL", "PENDING");

        verify(notificationRepository).save(any(Notification.class));
    }

    @Test
    void getUserNotifications_shouldReturnNotifications() {
        when(notificationRepository.findByBooking_User_UserEmail("test@example.com"))
                .thenReturn(List.of(new Notification()));

        List<Notification> result = notificationService.getUserNotifications("test@example.com");

        assertEquals(1, result.size());
    }
}