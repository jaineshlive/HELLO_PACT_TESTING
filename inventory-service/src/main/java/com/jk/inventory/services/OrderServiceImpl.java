package com.jk.inventory.services;

import com.jk.inventory.models.*;
import com.jk.inventory.repo.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepo orderRepo;

    public OrderServiceImpl(OrderRepo orderRepo) {
        this.orderRepo = orderRepo;
    }

    @Override
    public Order create(Order order) {
        order.setOrderId(UUID.randomUUID().toString());
        return orderRepo.save(order);
    }

    @Override
    public Order get(String orderId) {
        return orderRepo.findById(orderId).orElse(null);
    }

    @Override
    public List<Order> getAll() {
        return orderRepo.findAll();
    }
}
