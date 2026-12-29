
package com.ojasx.fleetflow_vehicle_service.controller;

import com.ojasx.fleetflow_vehicle_service.dto.VehicleRequestDTO;
import com.ojasx.fleetflow_vehicle_service.dto.VehicleResponseDTO;
import com.ojasx.fleetflow_vehicle_service.service.VehicleService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    // Constructor injection
    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @PostMapping
    public ResponseEntity<VehicleResponseDTO> registerVehicle(
            @RequestBody VehicleRequestDTO dto
    ) {

        VehicleResponseDTO responseDTO =
                vehicleService.registerVehicle(dto);

        return new ResponseEntity<>(
                responseDTO,
                HttpStatus.CREATED
        );
    }
}
