package com.jk.inventory_client.models;

import lombok.*;

@Data
@Builder
public class OrderItem {

    private String productId;
    private int quantity;
    private double price;  // unit price at the time of ordering
}

