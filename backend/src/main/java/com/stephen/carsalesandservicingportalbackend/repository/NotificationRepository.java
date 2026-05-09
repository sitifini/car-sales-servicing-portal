package com.stephen.carsalesandservicingportalbackend.repository;

import com.stephen.carsalesandservicingportalbackend.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByBooking_User_UserEmail(String userEmail);
}