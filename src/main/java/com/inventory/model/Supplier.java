package com.inventory.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "suppliers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    // Constructor matching original: Supplier(String name)
    public Supplier(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Supplier: " + name;
    }
}
