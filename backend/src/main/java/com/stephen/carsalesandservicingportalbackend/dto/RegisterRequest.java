package com.stephen.carsalesandservicingportalbackend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {

    @Email
    @NotBlank
    private String userEmail;

    @NotBlank
    private String userPassword;
}
