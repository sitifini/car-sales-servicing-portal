package com.stephen.carsalesandservicingportalbackend.entity;

import com.stephen.carsalesandservicingportalbackend.enums.BookingStatus;
import com.stephen.carsalesandservicingportalbackend.enums.BookingType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
@Data
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    @Column(nullable = false)
    private Long carId;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingType bookingType;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime scheduledTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus bookingStatus = BookingStatus.BOOKED;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

}
