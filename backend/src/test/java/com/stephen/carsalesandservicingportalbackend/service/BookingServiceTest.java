package com.stephen.carsalesandservicingportalbackend.service;

import com.stephen.carsalesandservicingportalbackend.dto.BookingRequest;
import com.stephen.carsalesandservicingportalbackend.entity.Booking;
import com.stephen.carsalesandservicingportalbackend.entity.Car;
import com.stephen.carsalesandservicingportalbackend.entity.User;
import com.stephen.carsalesandservicingportalbackend.enums.BookingType;
import com.stephen.carsalesandservicingportalbackend.repository.BookingRepository;
import com.stephen.carsalesandservicingportalbackend.repository.CarRepository;
import com.stephen.carsalesandservicingportalbackend.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private CarRepository carRepository;

    @InjectMocks
    private BookingService bookingService;

    @Test
    void createBooking_shouldSaveBooking_whenValid() {
        BookingRequest request = new BookingRequest();
        request.setCarId(1L);
        request.setBookingType(BookingType.TEST_DRIVE);
        request.setScheduledTime(LocalDateTime.now().plusDays(1));

        User user = new User();
        user.setUserEmail("test@example.com");

        Car car = new Car();
        car.setCarId(1L);
        car.setListingStatus("AVAILABLE");

        when(userRepository.findByUserEmail("test@example.com")).thenReturn(Optional.of(user));
        when(carRepository.findById(1L)).thenReturn(Optional.of(car));
        when(bookingRepository.save(any(Booking.class))).thenReturn(new Booking());

        Booking result = bookingService.createBooking(request, "test@example.com");

        assertNotNull(result);
        verify(bookingRepository).save(any(Booking.class));
    }

    @Test
    void createBooking_shouldThrowException_whenCarNotAvailable() {
        BookingRequest request = new BookingRequest();
        request.setCarId(1L);
        request.setBookingType(BookingType.TEST_DRIVE);
        request.setScheduledTime(LocalDateTime.now().plusDays(1));

        User user = new User();
        user.setUserEmail("test@example.com");

        Car car = new Car();
        car.setCarId(1L);
        car.setListingStatus("SOLD");

        when(userRepository.findByUserEmail("test@example.com")).thenReturn(Optional.of(user));
        when(carRepository.findById(1L)).thenReturn(Optional.of(car));

        Exception exception = assertThrows(RuntimeException.class, () ->
                bookingService.createBooking(request, "test@example.com")
        );

        assertEquals("Selected car is not available", exception.getMessage());
    }

    @Test
    void createBooking_shouldThrowException_whenCarNotFound() {
        BookingRequest request = new BookingRequest();
        request.setCarId(1L);
        request.setBookingType(BookingType.TEST_DRIVE);
        request.setScheduledTime(LocalDateTime.now().plusDays(1));

        User user = new User();
        user.setUserEmail("test@example.com");

        when(userRepository.findByUserEmail("test@example.com")).thenReturn(Optional.of(user));
        when(carRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () ->
                bookingService.createBooking(request, "test@example.com")
        );
    }
}