package com.ojasx.fleetflow_vehicle_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.text.DateFormat;
import java.time.LocalDate;

@Data
@Entity
public class VehicleEntity {
    @Id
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
