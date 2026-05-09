package com.stephen.carsalesandservicingportalbackend.service;

import com.stephen.carsalesandservicingportalbackend.entity.Booking;
import com.stephen.carsalesandservicingportalbackend.entity.Notification;
import com.stephen.carsalesandservicingportalbackend.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public void createNotification(Booking booking, String channel, String notificationStatus) {
        Notification notification = new Notification();
        notification.setBooking(booking);
        notification.setChannel(channel);
        notification.setNotificationStatus(notificationStatus);

        notificationRepository.save(notification);
    }

    public List<Notification> getUserNotifications(String userEmail) {
        return notificationRepository.findByBooking_User_UserEmail(userEmail);
    }
}