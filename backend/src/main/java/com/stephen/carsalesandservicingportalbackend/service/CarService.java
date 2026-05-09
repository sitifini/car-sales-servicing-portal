package com.stephen.carsalesandservicingportalbackend.service;

import com.stephen.carsalesandservicingportalbackend.dto.CarRequest;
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

    public Car createCar(CarRequest request) {
        Car car = new Car();

        car.setCategoryId(request.getCategoryId());
        car.setMake(request.getMake());
        car.setModel(request.getModel());
        car.setYear(request.getYear());
        car.setPrice(request.getPrice());
        car.setListingStatus("AVAILABLE");

        return carRepository.save(car);
    }

    public Car updateCarStatus(Long carId, String status) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new IllegalArgumentException("Car not found"));

        car.setListingStatus(status.toUpperCase());

        return carRepository.save(car);
    }

    public Car removeCar(Long carId) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new IllegalArgumentException("Car not found"));

        car.setListingStatus("REMOVED");

        return carRepository.save(car);
    }
}