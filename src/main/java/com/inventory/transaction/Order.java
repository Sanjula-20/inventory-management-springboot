package com.inventory.transaction;

import jakarta.persistence.*;
import lombok.*;

@MappedSuperclass
@Data
@NoArgsConstructor
public abstract class Order {

    private String orderId;
    private String orderDate;
    private double totalAmount;
    private String paymentStatus;
    private String orderStatus;
    private String createdBy;
    private String approvedBy;
    private String remarks;
    private double taxAmount;
    private double discountAmount;

    public abstract void processOrder();
}
