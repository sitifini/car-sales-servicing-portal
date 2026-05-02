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
    void createCar_shouldSaveCarWithAvailableStatus() {
        CarRequest request = new CarRequest();
        request.setCategoryId(1L);
        request.setMake("Toyota");
        request.setModel("Corolla");
        request.setYear(2020);
        request.setPrice(new BigDecimal("250000"));

        when(carRepository.save(any(Car.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Car result = carService.createCar(request);

        assertEquals("Toyota", result.getMake());
        assertEquals("AVAILABLE", result.getListingStatus());
        verify(carRepository).save(any(Car.class));
    }
}