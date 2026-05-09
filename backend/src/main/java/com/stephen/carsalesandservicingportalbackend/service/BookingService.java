package com.stephen.carsalesandservicingportalbackend.service;

import com.stephen.carsalesandservicingportalbackend.dto.BookingRequest;
import com.stephen.carsalesandservicingportalbackend.entity.Booking;
import com.stephen.carsalesandservicingportalbackend.entity.Car;
import com.stephen.carsalesandservicingportalbackend.entity.User;
import com.stephen.carsalesandservicingportalbackend.enums.BookingStatus;
import com.stephen.carsalesandservicingportalbackend.repository.BookingRepository;
import com.stephen.carsalesandservicingportalbackend.repository.CarRepository;
import com.stephen.carsalesandservicingportalbackend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final CarRepository carRepository;
    private final NotificationService notificationService;

    public BookingService(
            BookingRepository bookingRepository,
            UserRepository userRepository,
            CarRepository carRepository,
            NotificationService notificationService
    ) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.carRepository = carRepository;
        this.notificationService = notificationService;
    }

    public Booking createBooking(BookingRequest request, String userEmail) {

        User user = userRepository.findByUserEmail(userEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Car car = carRepository.findById(request.getCarId())
                .orElseThrow(() -> new IllegalArgumentException("Car not found"));

        if (!"AVAILABLE".equalsIgnoreCase(car.getListingStatus())) {
            throw new IllegalArgumentException("Selected car is not available");
        }

        Booking booking = new Booking();
        booking.setCarId(request.getCarId());
        booking.setBookingType(request.getBookingType());
        booking.setScheduledTime(request.getScheduledTime());
        booking.setUser(user);

        Booking savedBooking = bookingRepository.save(booking);

        notificationService.createNotification(savedBooking, "EMAIL", "PENDING");

        return savedBooking;
    }

    public List<Booking> getUserBookings(String userEmail) {
        User user = userRepository.findByUserEmail(userEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        return bookingRepository.findByUser(user);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking updateBookingStatus(Long bookingId, BookingStatus status) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));

        booking.setBookingStatus(status);

        Booking updatedBooking = bookingRepository.save(booking);

        notificationService.createNotification(updatedBooking, "EMAIL", "SENT");

        return updatedBooking;
    }
}