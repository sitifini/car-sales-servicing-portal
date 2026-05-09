package com.stephen.carsalesandservicingportalbackend.service;

import com.stephen.carsalesandservicingportalbackend.dto.BookingRequest;
import com.stephen.carsalesandservicingportalbackend.entity.Booking;
import com.stephen.carsalesandservicingportalbackend.entity.Car;
import com.stephen.carsalesandservicingportalbackend.entity.User;
import com.stephen.carsalesandservicingportalbackend.enums.BookingStatus;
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
import java.util.List;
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

    @Mock
    private NotificationService notificationService;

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

        doNothing().when(notificationService)
                .createNotification(any(Booking.class), eq("EMAIL"), eq("PENDING"));

        Booking result = bookingService.createBooking(request, "test@example.com");

        assertNotNull(result);
        verify(bookingRepository).save(any(Booking.class));
        verify(notificationService)
                .createNotification(any(Booking.class), eq("EMAIL"), eq("PENDING"));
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

        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                bookingService.createBooking(request, "test@example.com")
        );

        assertEquals("Selected car is not available", exception.getMessage());
        verify(bookingRepository, never()).save(any(Booking.class));
        verify(notificationService, never())
                .createNotification(any(Booking.class), anyString(), anyString());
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

        assertThrows(IllegalArgumentException.class, () ->
                bookingService.createBooking(request, "test@example.com")
        );

        verify(bookingRepository, never()).save(any(Booking.class));
        verify(notificationService, never())
                .createNotification(any(Booking.class), anyString(), anyString());
    }

    @Test
    void getUserBookings_shouldReturnUserBookings() {
        User user = new User();
        user.setUserEmail("test@example.com");

        when(userRepository.findByUserEmail("test@example.com")).thenReturn(Optional.of(user));
        when(bookingRepository.findByUser(user)).thenReturn(List.of(new Booking()));

        List<Booking> result = bookingService.getUserBookings("test@example.com");

        assertEquals(1, result.size());
        verify(bookingRepository).findByUser(user);
    }

    @Test
    void getAllBookings_shouldReturnAllBookings() {
        when(bookingRepository.findAll()).thenReturn(List.of(new Booking()));

        List<Booking> result = bookingService.getAllBookings();

        assertEquals(1, result.size());
        verify(bookingRepository).findAll();
    }

    @Test
    void updateBookingStatus_shouldUpdateStatusAndCreateNotification() {
        Booking booking = new Booking();

        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));
        when(bookingRepository.save(any(Booking.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Booking result = bookingService.updateBookingStatus(1L, BookingStatus.COMPLETED);

        assertEquals(BookingStatus.COMPLETED, result.getBookingStatus());
        verify(bookingRepository).save(booking);
        verify(notificationService)
                .createNotification(any(Booking.class), eq("EMAIL"), eq("SENT"));
    }

    @Test
    void updateBookingStatus_shouldThrowException_whenBookingNotFound() {
        when(bookingRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () ->
                bookingService.updateBookingStatus(1L, BookingStatus.COMPLETED)
        );

        verify(notificationService, never())
                .createNotification(any(Booking.class), anyString(), anyString());
    }
}