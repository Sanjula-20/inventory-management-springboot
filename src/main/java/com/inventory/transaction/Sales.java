package com.inventory.transaction;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "sales")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Sales extends Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String salesId;
    private String customerId;
    private String saleDate;
    private String paymentMode;
    private String invoiceNumber;

    @Override
    public void processOrder() {
        System.out.println("Processing Sales Order: " + salesId);
    }
}
