package com.stephen.carsalesandservicingportalbackend.service;

import com.stephen.carsalesandservicingportalbackend.dto.CarRequest;
import com.stephen.carsalesandservicingportalbackend.entity.Car;
import com.stephen.carsalesandservicingportalbackend.repository.CarRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CarServiceTest {

    @Mock
    private CarRepository carRepository;

    @InjectMocks
    private CarService carService;

    @Test
    void getAvailableCars_shouldReturnAvailableCars() {
        Car car = new Car();
        car.setListingStatus("AVAILABLE");

        when(carRepository.findByListingStatus("AVAILABLE"))
                .thenReturn(List.of(car));

        List<Car> result = carService.getAvailableCars();

        assertEquals(1, result.size());
        verify(carRepository).findByListingStatus("AVAILABLE");
    }

    @Test
    void getAllCars_shouldReturnAllCars() {
        when(carRepository.findAll()).thenReturn(List.of(new Car()));

        List<Car> result = carService.getAllCars();

        assertEquals(1, result.size());
        verify(carRepository).findAll();
    }

    @Test
    void createCar_shouldSaveCarWithAvailableStatus() {
        CarRequest request = new CarRequest();
        request.setCategoryId(1L);
        request.setMake("Toyota");
        request.setModel("Corolla");
        request.setYear(2020);
        request.setPrice(new BigDecimal("250000"));

        when(carRepository.save(any(Car.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Car result = carService.createCar(request);

        assertEquals("Toyota", result.getMake());
        assertEquals("AVAILABLE", result.getListingStatus());
        verify(carRepository).save(any(Car.class));
    }

    @Test
    void updateCarStatus_shouldUpdateStatus() {
        Car car = new Car();
        car.setCarId(1L);
        car.setListingStatus("AVAILABLE");

        when(carRepository.findById(1L)).thenReturn(Optional.of(car));
        when(carRepository.save(any(Car.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Car result = carService.updateCarStatus(1L, "SOLD");

        assertEquals("SOLD", result.getListingStatus());
        verify(carRepository).save(car);
    }

    @Test
    void removeCar_shouldSetStatusToRemoved() {
        Car car = new Car();
        car.setCarId(1L);
        car.setListingStatus("AVAILABLE");

        when(carRepository.findById(1L)).thenReturn(Optional.of(car));
        when(carRepository.save(any(Car.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Car result = carService.removeCar(1L);

        assertEquals("REMOVED", result.getListingStatus());
        verify(carRepository).save(car);
    }
}