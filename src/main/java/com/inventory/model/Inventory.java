package com.inventory.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "inventory_records")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String inventoryId;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private int availableStock;
    private int reservedStock;
    private int damagedStock;
    private String location;
    private double stockValue;
    private String lastUpdated;
    private String status;
    private String remarks;

    // Default constructor logic from original
    public Inventory(Product product) {
        this.product = product;
        this.availableStock = 0;
    }

    // addStock - same logic as original
    public void addStock(int qty) {
        availableStock += qty;
    }

    // reduceStock - same logic as original
    public void reduceStock(int qty) {
        if (qty <= availableStock) {
            availableStock -= qty;
        } else {
            System.out.println("Insufficient stock!");
        }
    }
}
