package com.inventory.transaction;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "purchase_orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class PurchaseOrder extends Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String purchaseOrderId;
    private String supplierId;
    private String expectedDeliveryDate;
    private String invoiceNumber;
    private String receivedStatus;

    @Override
    public void processOrder() {
        System.out.println("Processing Purchase Order: " + purchaseOrderId);
    }
}
