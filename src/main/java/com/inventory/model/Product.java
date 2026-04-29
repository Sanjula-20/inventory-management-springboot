package com.inventory.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
public class Product {

    @Id
    @Column(name = "product_id")
    private String productId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private double price;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false)
    private String status;

    private String createdBy;
    private String updatedBy;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructor matching original console logic: Product(name, category, price, quantity, user)
    // productId is auto-generated as "P" + id by service layer
    public Product(String productId, String name, String category, double price, int quantity, String user) {
        this.productId = productId;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.status = "ACTIVE";
        this.createdBy = user;
        this.updatedBy = user;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // addStock - same logic as original
    public void addStock(int qty, String user) {
        this.quantity += qty;
        this.updatedBy = user;
        this.updatedAt = LocalDateTime.now();
    }

    // reduceStock - same logic as original
    public void reduceStock(int qty, String user) {
        this.quantity -= qty;
        this.updatedBy = user;
        this.updatedAt = LocalDateTime.now();
    }

    // updatePrice - same logic as original
    public void updatePrice(double newPrice, String user) {
        this.price = newPrice;
        this.updatedBy = user;
        this.updatedAt = LocalDateTime.now();
    }

    // deactivate - same logic as original
    public void deactivate(String user) {
        this.status = "INACTIVE";
        this.updatedBy = user;
        this.updatedAt = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return productId + "  |  " +
                name + "  |  " +
                category + "  |  Price: " +
                price + "  |  Qty: " +
                quantity + "  |  Status: " +
                status;
    }
}
