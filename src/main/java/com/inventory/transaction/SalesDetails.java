package com.inventory.transaction;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "sales_details")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalesDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String salesDetailId;
    private String salesId;
    private String productId;
    private int quantitySold;
    private double unitPrice;
    private double discount;
    private double tax;
    private double totalPrice;
    private String returnStatus;
    private String remarks;

    // Same logic as original
    public void calculateTotal() {
        totalPrice = (quantitySold * unitPrice) - discount + tax;
        System.out.println("Sales Item Total = " + totalPrice);
    }
}
