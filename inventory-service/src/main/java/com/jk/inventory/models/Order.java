package com.jk.inventory.models;

import lombok.*;

import java.time.Instant;
import java.util.List;

@Data
@Builder
public class Order {

    private String orderId;
    private String customerId;
    private List<OrderItem> items;
    private double totalAmount;
    private String status;         // PENDING, PAID, SHIPPED, DELIVERED, CANCELLED

}

