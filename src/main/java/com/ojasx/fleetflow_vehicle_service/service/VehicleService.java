package com.ojasx.fleetflow_vehicle_service.service;

import com.ojasx.fleetflow_vehicle_service.dto.VehicleRequestDTO;
import com.ojasx.fleetflow_vehicle_service.dto.VehicleResponseDTO;
import com.ojasx.fleetflow_vehicle_service.entity.VehicleEntity;
import com.ojasx.fleetflow_vehicle_service.repository.VehicleRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    // Register a new vehicle
    public VehicleResponseDTO registerVehicle(VehicleRequestDTO dto) {

        // Step 1: Convert DTO into Entity
        VehicleEntity vehicleEntity = new VehicleEntity();

        vehicleEntity.setRegistrationNumber(dto.getRegistrationNumber());
        vehicleEntity.setVehicleType(dto.getVehicleType());
        vehicleEntity.setBrand(dto.getBrand());
        vehicleEntity.setModel(dto.getModel());
        vehicleEntity.setAssignedDriver(dto.getAssignedDriver());
        vehicleEntity.setStatus(dto.getStatus());
        vehicleEntity.setInsuranceExpiry(dto.getInsuranceExpiry());
        vehicleEntity.setFuelType(dto.getFuelType());
        vehicleEntity.setYear(dto.getYear());
        vehicleEntity.setOdometer(dto.getOdometer());
        vehicleEntity.setVehicleIdentificationNumber(
                dto.getVehicleIdentificationNumber()
        );

        // Step 2: Save vehicle in database
        VehicleEntity savedVehicle =
                vehicleRepository.save(vehicleEntity);

        // Step 3: Map Entity to Response DTO
        return mapToResponse(savedVehicle);
    }

    // Convert VehicleEntity into VehicleResponseDTO
    public VehicleResponseDTO mapToResponse(VehicleEntity vehicle) {

        return VehicleResponseDTO.builder()
                .registrationNumber(vehicle.getRegistrationNumber())
                .vehicleType(vehicle.getVehicleType())
                .brand(vehicle.getBrand())
                .model(vehicle.getModel())
                .assignedDriver(vehicle.getAssignedDriver())
                .status(vehicle.getStatus())
                .insuranceExpiry(vehicle.getInsuranceExpiry())
                .fuelType(vehicle.getFuelType())
                .year(vehicle.getYear())
                .odometer(vehicle.getOdometer())
                .vehicleIdentificationNumber(
                        vehicle.getVehicleIdentificationNumber()
                )
                .build();
    }

    public List<VehicleResponseDTO> getAllVehicles() {
        return vehicleRepository.findAll()
                .stream()
                .map(vehicle -> mapToResponse(vehicle))
                .toList();
    }
}
