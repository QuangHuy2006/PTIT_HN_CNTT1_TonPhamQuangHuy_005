package org.example.a.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;
@Entity
@Table(name = "service_category")
@Getter
@Setter
public class ServiceCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Min(value = 3, message = "Name must be at least 3 characters long")
    @Column(name = "name", nullable = false, length = 100)
    private String name;
    @Column(name = "baseFare")
    private Double baseFare;

    @ManyToOne
    @JoinColumn(name = "vehicleId")
    private Vehicle vehicle;
}
