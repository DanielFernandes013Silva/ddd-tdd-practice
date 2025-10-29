package com.ddd.application.service;

import com.ddd.application.entity.Product;

import java.math.BigDecimal;
import java.util.List;

public class ProductService {

    public static void increasePrice(final List<Product> products, final BigDecimal aNewPrice) {
        products.forEach(it -> it.changePrice(aNewPrice));
    }
}
