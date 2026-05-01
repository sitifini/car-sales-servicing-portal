package com.stephen.carsalesandservicingportalbackend.service;

import com.stephen.carsalesandservicingportalbackend.dto.BookingRequest;
import com.stephen.carsalesandservicingportalbackend.entity.Booking;
import com.stephen.carsalesandservicingportalbackend.entity.Car;
import com.stephen.carsalesandservicingportalbackend.entity.User;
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

    public BookingService(
            BookingRepository bookingRepository,
            UserRepository userRepository,
            CarRepository carRepository
    ) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.carRepository = carRepository;
    }

    public Booking createBooking(BookingRequest request, String userEmail) {

        User user = userRepository.findByUserEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Car car = carRepository.findById(request.getCarId())
                .orElseThrow(() -> new RuntimeException("Car not found"));

        if (!"AVAILABLE".equalsIgnoreCase(car.getListingStatus())) {
            throw new IllegalArgumentException("Selected car is not available");
        }

        Booking booking = new Booking();
        booking.setCarId(request.getCarId());
        booking.setBookingType(request.getBookingType());
        booking.setScheduledTime(request.getScheduledTime());
        booking.setUser(user);

        return bookingRepository.save(booking);
    }

    public List<Booking> getUserBookings(String userEmail) {
        User user = userRepository.findByUserEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return bookingRepository.findByUser(user);
    }
}