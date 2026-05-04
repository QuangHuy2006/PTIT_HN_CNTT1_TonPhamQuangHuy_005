package org.example.a.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.a.model.ServiceCategory;

import java.time.LocalDate;

@Entity
@Table(name = "vehicles")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "manufacture_year")
    private Integer manufacture_year;
    @Column(name = "license_plate", nullable = false, length = 20)
    private String license_plate;
    @Column(name = "driver_name", nullable = false)
    private String driver_name;
    @Past(message = "Join date can not be in the future")
    @Column(name = "join_date")
    private LocalDate join_date;
    @Column(name = "vehicle_image")
    private String vehicle_image;
    @Column(name = "category")
    private String category;
    @Column(name = "is_active")
    private Boolean is_active;

}
