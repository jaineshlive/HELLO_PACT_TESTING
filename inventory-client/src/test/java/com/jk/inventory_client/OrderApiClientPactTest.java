package com.jk.inventory_client;

import au.com.dius.pact.consumer.dsl.*;
import au.com.dius.pact.consumer.junit5.*;
import au.com.dius.pact.core.model.*;
import au.com.dius.pact.core.model.annotations.Pact;
import com.jk.inventory_client.models.*;
import com.jk.inventory_client.models.Order;
import com.jk.inventory_client.services.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.boot.test.context.*;
import org.springframework.test.context.*;
import org.springframework.web.reactive.function.client.*;
import org.wiremock.spring.*;

import java.util.*;

@ExtendWith(PactConsumerTestExt.class)
@PactTestFor(providerName = "InventoryService", port = "1234")
public class OrderApiClientPactTest {

    @Pact(provider = "InventoryService", consumer = "InventoryClient")
    public RequestResponsePact singleOrder(PactDslWithProvider builder) {
        PactDslJsonBody response = new PactDslJsonBody()
                .stringValue("orderId", "002")
                .stringType("customerId", "U1")
                .decimalType("totalAmount", 2297.0)
                .stringType("status", "DELIVERED")
                .array("items")
                    .object()
                        .stringType("productId", "P101")
                        .integerType("quantity", 2)
                        .decimalType("price", 499.0)
                    .closeObject()
                    .object()
                        .stringType("productId", "P202")
                        .integerType("quantity", 1)
                        .decimalType("price", 1299.0)
                    .closeObject()
                .closeArray()
                .asBody();


        return builder.given("Order with Id 002 exists")
                .uponReceiving("GET /orders/002")
                .path("/orders/002")
                .willRespondWith()
                    .status(200)
                .body(response)
                .toPact();
    }

    @Test
    @PactTestFor(pactMethod = "singleOrder", pactVersion = PactSpecVersion.V3)
    public void testGetById() {
        OrderClientService orderClientService = new OrderClientService(WebClient.builder().baseUrl("http://localhost:1234/orders").build());
        orderClientService.getOrder("002");
        com.jk.inventory_client.models.Order orderReceived =  orderClientService.getOrder("002").block();
        com.jk.inventory_client.models.Order orderExpected = Order.builder().
                orderId("002").
                customerId("U1").
                items(List.of(
                        OrderItem.builder().productId("P101").quantity(2).price(499).build(),
                        OrderItem.builder().productId("P202").quantity(1).price(1299).build())
                )
                .totalAmount(2297)
                .status("DELIVERED")
                .build();

        Assertions.assertEquals(orderReceived, orderExpected);
    }
}
