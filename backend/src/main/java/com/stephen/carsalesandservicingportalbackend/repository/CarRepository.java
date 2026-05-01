package com.stephen.carsalesandservicingportalbackend.repository;

import com.stephen.carsalesandservicingportalbackend.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByListingStatus(String listingStatus);
}