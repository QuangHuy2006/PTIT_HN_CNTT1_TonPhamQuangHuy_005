package org.example.a.service;

import org.example.a.model.Vehicle;

import java.util.List;

public interface TransportService {
    List<Vehicle> findAllVehicles();

    Vehicle findVehicleById(Long id);

    void saveVehicle(Vehicle vehicle);

    void deleteVehicleById(Long id);
}
