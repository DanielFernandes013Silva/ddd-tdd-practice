package com.ddd.application.entity;

import java.math.BigDecimal;
import java.util.List;

public class Order {

    private final String id;
    private final String customerId;
    private List<OrderItem> items;
    private BigDecimal total;

    public Order(final String id, final String customerId, final List<OrderItem> items) {
        this.id = id;
        this.customerId = customerId;
        this.items = items;
        this.total = this.items != null ? getTotal() : BigDecimal.ZERO;
        validate();
    }

    public BigDecimal getTotal() {
        return this.items.stream()
                .map(OrderItem::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public static Order newOrder(final String anId, final String aCustomerId, final List<OrderItem> aItems) {
        return new Order(
                anId,
                aCustomerId,
                aItems
        );
    }

    private void validate() {
        if (this.id == null || this.id.isBlank()) {
            throw new IllegalArgumentException("'id' must not be null or blank");
        }
        if (this.customerId == null || this.customerId.isBlank()) {
            throw new IllegalArgumentException("'customerId' must not be null or blank");
        }
        if (this.items == null || this.items.isEmpty()) {
            throw new IllegalArgumentException("'items' must not be null or empty");
        }
    }

    public String getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<OrderItem> getItems() {
        return items;
    }


}
