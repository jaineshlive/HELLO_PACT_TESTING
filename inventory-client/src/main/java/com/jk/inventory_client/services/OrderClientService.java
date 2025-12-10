package com.jk.inventory_client.services;

import com.jk.inventory_client.models.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class OrderClientService {

    private final WebClient orderApiClient;

    @Autowired
    public OrderClientService(WebClient orderApiClient) {
        this.orderApiClient = orderApiClient;
    }

    // GET /orders/{id}
    public Mono<Order> getOrder(String orderId) {
        return orderApiClient.get()
                .uri("/{id}", orderId)
                .retrieve()
                .bodyToMono(Order.class);
    }

    // GET /orders
    public Mono<List<Order>> getAllOrders() {
        return orderApiClient.get()
                .retrieve()
                .bodyToFlux(Order.class)
                .collectList();
    }
}

