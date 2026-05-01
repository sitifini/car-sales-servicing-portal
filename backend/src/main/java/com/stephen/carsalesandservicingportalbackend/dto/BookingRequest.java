package com.stephen.carsalesandservicingportalbackend.dto;

import com.stephen.carsalesandservicingportalbackend.enums.BookingType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BookingRequest {

    @NotNull
    private Long carId;

    @NotNull
    private BookingType bookingType;

    @NotNull
    private LocalDateTime scheduledTime;
}