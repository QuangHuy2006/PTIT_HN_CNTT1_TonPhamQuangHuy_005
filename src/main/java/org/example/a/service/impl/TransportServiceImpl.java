package org.example.a.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.a.model.Vehicle;
import org.example.a.repository.TransportRepo;
import org.example.a.service.TransportService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransportServiceImpl implements TransportService {
    private final TransportRepo transportRepo;

    @Override
    public List<Vehicle> findAllVehicles() {
        return transportRepo.findAll();
    }

    @Override
    public Vehicle findVehicleById(Long id) {
        return transportRepo.findById(id).orElse(null);
    }

    @Override
    public void saveVehicle(Vehicle vehicle) {
        transportRepo.save(vehicle);
    }

    @Override
    public void deleteVehicleById(Long id) {
        transportRepo.deleteById(id);
    }
}