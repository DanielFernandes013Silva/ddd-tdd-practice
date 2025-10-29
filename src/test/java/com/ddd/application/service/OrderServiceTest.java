package com.ddd.application.service;

import com.ddd.application.entity.Order;
import com.ddd.application.entity.OrderItem;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderServiceTest {

    @Test
    public void givenAValidAnyOrders_whenCallsGetTotal_thenGetTotalOfAllOrders() {

        final var expectedOrderId = UUID.randomUUID().toString();
        final var expectedCustomerId = UUID.randomUUID().toString();
        final var expectedAOneOrderItemId = UUID.randomUUID().toString();
        final var expectedATwoOrderItemId = UUID.randomUUID().toString();
        final var expectedAOneOrderItem = OrderItem.newOrderItem(expectedAOneOrderItemId, "Item", BigDecimal.valueOf(1000));
        final var expectedATwoOrderItem = OrderItem.newOrderItem(expectedATwoOrderItemId, "Item 2", BigDecimal.valueOf(1000));
        final var expectedTotalOrder = BigDecimal.valueOf(4000);

        final var expectedItems = List.of(expectedAOneOrderItem, expectedATwoOrderItem);
        final var aOneOrder = Order.newOrder(expectedOrderId, expectedCustomerId, expectedItems);
        final var aSecondOrder = Order.newOrder(expectedOrderId, expectedCustomerId, expectedItems);
        final var expectedAllOrders = List.of(aOneOrder, aSecondOrder);

        final var actualTotal = OrderService.getTotal(expectedAllOrders);

        assertEquals(expectedTotalOrder, actualTotal);
    }
}
