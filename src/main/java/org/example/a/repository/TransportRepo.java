package org.example.a.repository;

import org.example.a.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransportRepo extends JpaRepository<Vehicle, Long> {
}
