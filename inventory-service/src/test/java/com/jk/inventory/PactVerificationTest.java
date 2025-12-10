package com.jk.inventory;

import au.com.dius.pact.provider.junit5.*;
import au.com.dius.pact.provider.junitsupport.*;
import au.com.dius.pact.provider.junitsupport.loader.*;
import com.jk.inventory.models.*;
import com.jk.inventory.models.Order;
import com.jk.inventory.services.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.*;
import org.mockito.*;
import org.springframework.boot.test.context.*;
import org.springframework.boot.test.mock.mockito.*;
import org.springframework.boot.test.web.server.*;
import org.springframework.context.annotation.*;
import org.springframework.test.context.bean.override.mockito.*;

import java.util.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Provider("InventoryService")
@PactFolder("pacts")
public class PactVerificationTest {

    @LocalServerPort
    private int port;

    @MockitoBean
    private OrderService orderService;

    @BeforeEach
    void setup(PactVerificationContext context) {
        context.setTarget(new HttpTestTarget("localhost", port));
    }

    @State(value = "Order with Id 002 exists", action = StateChangeAction.SETUP)
    public void orderExists() {
        Order order = Order.builder()
                .orderId("002")
                .customerId("U1")
                .items(List.of(OrderItem.builder()
                                .productId("P10")
                                .quantity(8787)
                                .price(499).build(),
                        OrderItem.builder()
                                .productId("P101")
                                .quantity(2)
                                .price(499).build()
                        ))
                .totalAmount(2297)
                .status("DELIVERED")
                .build();

        Mockito.when(orderService.get("002")).thenReturn(order);
    }

    @TestTemplate
    @ExtendWith(PactVerificationInvocationContextProvider.class)
    void pactVerificationTestTemplate(PactVerificationContext context) {
        context.verifyInteraction();
    }
}
