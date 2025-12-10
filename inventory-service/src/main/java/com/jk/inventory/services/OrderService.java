package com.jk.inventory.services;

import com.jk.inventory.models.*;

import java.util.List;

public interface OrderService {

    Order create(Order order);

    Order get(String orderId);

    List<Order> getAll();
}
