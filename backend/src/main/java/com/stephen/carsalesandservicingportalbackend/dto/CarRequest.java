package com.stephen.carsalesandservicingportalbackend.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CarRequest {

    private Long categoryId;
    private String make;
    private String model;
    private Integer year;
    private BigDecimal price;
}