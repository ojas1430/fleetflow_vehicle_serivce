package com.ojasx.fleetflow_vehicle_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.cglib.core.Local;

import java.text.DateFormat;
import java.time.LocalDate;

@Data
public class VehicleRequestDTO {

    @NotBlank
    private String registrationNumber;
    public String vehicleType;
    public String brand;
    public String model;
    public String assignedDriver;
    public String status;
    public LocalDate insuranceExpiry;
    public String fuelType;
    public int year;
    public int odometer;
    public String vehicleIdentificationNumber;
}
