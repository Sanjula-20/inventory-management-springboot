package com.inventory.transaction;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "stock_transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // type: "IN" for purchase, "OUT" for sale — same as original
    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private int quantity;

    private LocalDateTime transactionDate;

    // Constructor matching original: StockTransaction(type, productName, quantity)
    public StockTransaction(String type, String productName, int quantity) {
        this.type = type;
        this.productName = productName;
        this.quantity = quantity;
        this.transactionDate = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return type + " | " + productName + " | Qty: " + quantity;
    }
}
