package com.ojasx.fleetflow_vehicle_service.repository;

import com.ojasx.fleetflow_vehicle_service.entity.VehicleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<VehicleEntity,String> {

}
