package com.jk.inventory_client.apis;

import com.jk.inventory_client.models.*;
import com.jk.inventory_client.services.*;
import lombok.*;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/client/orders")
public class OrderClientApi {

    private final OrderClientService orderClient;

    public OrderClientApi(OrderClientService orderClient) {
        this.orderClient = orderClient;
    }

    @GetMapping("/{id}")
    public Mono<Order> get(@PathVariable String id) {
        return orderClient.getOrder(id);
    }

    @GetMapping
    public Mono<List<Order>> getAll() {
        return orderClient.getAllOrders();
    }
}
