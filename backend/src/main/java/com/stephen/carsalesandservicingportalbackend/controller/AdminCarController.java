package com.stephen.carsalesandservicingportalbackend.controller;

import com.stephen.carsalesandservicingportalbackend.dto.CarRequest;
import com.stephen.carsalesandservicingportalbackend.entity.Car;
import com.stephen.carsalesandservicingportalbackend.service.CarService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/cars")
public class AdminCarController {

    private final CarService carService;

    public AdminCarController(CarService carService) {
        this.carService = carService;
    }

    @PostMapping
    public Car createCar(@RequestBody CarRequest request) {
        return carService.createCar(request);
    }

    @PutMapping("/{carId}/status")
    public Car updateCarStatus(
            @PathVariable Long carId,
            @RequestParam String status
    ) {
        return carService.updateCarStatus(carId, status);
    }

    @PutMapping("/{carId}/remove")
    public Car removeCar(@PathVariable Long carId) {
        return carService.removeCar(carId);
    }
}