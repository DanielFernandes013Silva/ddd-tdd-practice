package com.ddd.application.entity;

import java.math.BigDecimal;

public class OrderItem {

    private String id;
    private String name;
    private BigDecimal price;

    public OrderItem(String id, String name, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public static OrderItem newOrderItem(final String anId, final String aName, final BigDecimal aPrice) {
        return new OrderItem(anId, aName, aPrice);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
