package com.ddd.application.entity;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class OrderTest {

    @Test
    public void givenAValidCustomer_whenCallsCreateCustomer_thenShouldReturnNewCustomer() {
        final var expectedId = UUID.randomUUID().toString();
        final var expectedCustomerId = UUID.randomUUID().toString();
        final var expectedOrderItemId = UUID.randomUUID().toString();
        final var expectedOrderItemName = UUID.randomUUID().toString();
        final var expectedOrderItemPrice = new BigDecimal("100.99");

        final var expectedOrderItem = OrderItem.newOrderItem(expectedOrderItemId, expectedOrderItemName,  expectedOrderItemPrice);
        final var expectedItems = List.of(expectedOrderItem, expectedOrderItem);

        final var actualCustomer = Order.newOrder(expectedId, expectedCustomerId, expectedItems);

        assertEquals(expectedId, actualCustomer.getId());
        assertEquals(expectedCustomerId, actualCustomer.getCustomerId());
        assertEquals(expectedOrderItemId, actualCustomer.getItems().get(0).getId());
    }

    @Test
    public void givenAInvalidId_whenCallsCreateCustomer_thenShouldThrowError(){
        final var expectedCustomerId = UUID.randomUUID().toString();
        final var expectedOrderItemId = UUID.randomUUID().toString();
        final var expectedOrderItemName = UUID.randomUUID().toString();
        final var expectedOrderItemPrice = new BigDecimal("100.99");
        final var expectedErrorMessage = "'id' must not be null or blank";

        final var expectedOrderItem = OrderItem.newOrderItem(expectedOrderItemId, expectedOrderItemName,  expectedOrderItemPrice);
        final var expectedItems = List.of(expectedOrderItem, expectedOrderItem);

        final var actualException = assertThrows(IllegalArgumentException.class, () -> Order.newOrder(null, expectedCustomerId, expectedItems));

        assertEquals(expectedErrorMessage, actualException.getMessage());
    }

    @Test
    public void givenAInvalidCustomerId_whenCallsCreateCustomer_thenShouldThrowError(){
        final var expectedId = UUID.randomUUID().toString();
        final var expectedOrderItemId = UUID.randomUUID().toString();
        final var expectedOrderItemName = UUID.randomUUID().toString();
        final var expectedOrderItemPrice = new BigDecimal("100.99");
        final var expectedErrorMessage = "'customerId' must not be null or blank";

        final var expectedOrderItem = OrderItem.newOrderItem(expectedOrderItemId, expectedOrderItemName,  expectedOrderItemPrice);
        final var expectedItems = List.of(expectedOrderItem, expectedOrderItem);

        final var actualException = assertThrows(IllegalArgumentException.class, () -> Order.newOrder(expectedId, null, expectedItems));

        assertEquals(expectedErrorMessage, actualException.getMessage());
    }

    @Test
    public void givenAInvalidItems_whenCallsCreateCustomer_thenShouldThrowError(){
        final var expectedId = UUID.randomUUID().toString();
        final var expectedCustomerId = UUID.randomUUID().toString();

        final var expectedErrorMessage = "'items' must not be null or empty";

        final var actualException = assertThrows(IllegalArgumentException.class, () -> Order.newOrder(expectedId, expectedCustomerId, null));

        assertEquals(expectedErrorMessage, actualException.getMessage());
    }
}
