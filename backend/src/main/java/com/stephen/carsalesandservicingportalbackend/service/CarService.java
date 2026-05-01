package com.stephen.carsalesandservicingportalbackend.service;

import com.stephen.carsalesandservicingportalbackend.entity.Car;
import com.stephen.carsalesandservicingportalbackend.repository.CarRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService {

    private final CarRepository carRepository;

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public List<Car> getAvailableCars() {
        return carRepository.findByListingStatus("AVAILABLE");
    }

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }
}