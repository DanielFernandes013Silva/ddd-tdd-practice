package com.ddd.application.service;

import com.ddd.application.entity.Order;

import java.math.BigDecimal;
import java.util.List;

public class OrderService {

    public static BigDecimal getTotal(final List<Order> orders) {
        return orders.stream()
        .map(Order::getTotal)
        .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
