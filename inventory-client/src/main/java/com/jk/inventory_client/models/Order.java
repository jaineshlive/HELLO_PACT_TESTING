package com.jk.inventory_client.models;

import lombok.*;

import java.time.*;
import java.util.*;

@Data
@Builder
public class Order {

    private String orderId;
    private String customerId;
    private List<OrderItem> items;
    private double totalAmount;
    private String status;         // PENDING, PAID, SHIPPED, DELIVERED, CANCELLED

}

