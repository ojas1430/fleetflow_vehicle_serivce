package com.ojasx.fleetflow_vehicle_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "vehicles")
public class VehicleEntity {

    @Id
    private String registrationNumber;

    private String vehicleType;

    private String brand;

    private String model;

    private String assignedDriver;

    private String status;

    private LocalDate insuranceExpiry;

    private String fuelType;

    private int year;

    private int odometer;

    private String vehicleIdentificationNumber;
}
