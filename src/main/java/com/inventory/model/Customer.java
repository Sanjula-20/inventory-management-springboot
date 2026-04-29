package com.inventory.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    // Constructor matching original: Customer(String name)
    public Customer(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Customer: " + name;
    }
}
