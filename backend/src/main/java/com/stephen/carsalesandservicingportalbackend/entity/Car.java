package com.stephen.carsalesandservicingportalbackend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "cars")
@Data
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long carId;

    private Long categoryId;

    private String make;

    private String model;

    private Integer year;

    private BigDecimal price;

    private String listingStatus;
}