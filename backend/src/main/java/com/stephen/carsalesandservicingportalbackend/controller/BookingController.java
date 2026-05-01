package com.stephen.carsalesandservicingportalbackend.controller;

import com.stephen.carsalesandservicingportalbackend.dto.BookingRequest;
import com.stephen.carsalesandservicingportalbackend.entity.Booking;
import com.stephen.carsalesandservicingportalbackend.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public Booking createBooking(
            @Valid @RequestBody BookingRequest request,
            Principal principal) {

        String userEmail = principal.getName();
        return bookingService.createBooking(request, userEmail);
    }

    @GetMapping
    public List<Booking> getUserBookings(Principal principal) {
        String userEmail = principal.getName();
        return bookingService.getUserBookings(userEmail);
    }
}