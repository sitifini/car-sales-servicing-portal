package com.stephen.carsalesandservicingportalbackend.repository;

import com.stephen.carsalesandservicingportalbackend.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}