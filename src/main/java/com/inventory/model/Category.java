package com.inventory.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "categories")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    // Constructor matching original console logic: Category(String name)
    public Category(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Category: " + name;
    }
}
