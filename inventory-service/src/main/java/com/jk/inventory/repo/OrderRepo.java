package com.jk.inventory.repo;

import com.jk.inventory.models.*;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class OrderRepo {

    private final Map<String, Order> orders = new HashMap<>();

    public OrderRepo() {
        // Hardcoded sample orders
        Order o1 = Order.builder()
                .orderId("001")
                .customerId("U1")
                .items(List.of(OrderItem.builder()
                                .productId("P101")
                                .quantity(2)
                                .price(499).build(),
                        OrderItem.builder()
                                .productId("P101")
                                .quantity(2)
                                .price(499).build()
                ))
                .totalAmount(2297)
                .status("DELIVERED")
                .build();

        orders.put(o1.getOrderId(), o1);
    }

    // -------- Repository Methods --------

    public Order save(Order order) {
        orders.put(order.getOrderId(), order);
        return order;
    }

    public Optional<Order> findById(String orderId) {
        return Optional.ofNullable(orders.get(orderId));
    }

    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }
}