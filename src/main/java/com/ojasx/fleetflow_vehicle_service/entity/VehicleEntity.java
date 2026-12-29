package com.ojasx.fleetflow_vehicle_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.text.DateFormat;

@Entity
public class VehicleEntity {
    @Id
    private long registrationNumber;
    public String vehicleTye;
    public String brand;
    public String model;
    public String assignedDriver;
    public String status;
    public DateFormat insuranceExpiry;
    public String fuelType;
    public int year;
    public int odometer;
    public String vehicleIdentificationNumber;
}
