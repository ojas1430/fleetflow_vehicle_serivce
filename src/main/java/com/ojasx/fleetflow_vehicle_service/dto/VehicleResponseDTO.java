package com.ojasx.fleetflow_vehicle_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.text.DateFormat;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehicleResponseDTO {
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
