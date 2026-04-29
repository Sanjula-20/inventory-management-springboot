package com.inventory.transaction;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "purchase_order_details")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseOrderDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String purchaseOrderDetailId;
    private String purchaseOrderId;
    private String productId;
    private int quantityOrdered;
    private double unitPrice;
    private double discount;
    private double tax;
    private double totalPrice;
    private int receivedQuantity;
    private String remarks;

    // Same logic as original
    public void calculateTotal() {
        totalPrice = (quantityOrdered * unitPrice) - discount + tax;
        System.out.println("Purchase Order Item Total = " + totalPrice);
    }
}
