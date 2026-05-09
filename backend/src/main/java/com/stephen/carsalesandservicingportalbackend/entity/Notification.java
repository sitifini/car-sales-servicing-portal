package com.stephen.carsalesandservicingportalbackend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Data
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long notificationId;

    @ManyToOne
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @Column(nullable = false)
    private String channel;

    @Column(nullable = false)
    private String notificationStatus;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}