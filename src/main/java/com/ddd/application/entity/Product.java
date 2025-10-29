package com.ddd.application.entity;

import java.math.BigDecimal;

public class Product {

    private final String id;
    private String name;
    private BigDecimal price;

    public Product(final String id, final String name, final BigDecimal price) {
        this.id = id;
        this.name = name;
        this.price = price;
        validate();
    }

    public static Product newProduct(final String anId, final String aName, final BigDecimal anPrice) {
        return new Product(anId, aName, anPrice);
    }

    public void validate() {
        if (this.id == null || this.id.isBlank()) {
            throw new IllegalArgumentException("'id' must not be null or empty");
        }
        if (this.name == null || this.name.isEmpty()) {
            throw new IllegalArgumentException("'name' must not be null or empty");
        }
        if (this.price == null || this.price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("'price' must be greater than zero");
        }
    }

    public Product changeName(final String aName) {
        this.name = aName;
        this.validate();
        return this;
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

    public void changePrice(BigDecimal aNewPrice) {
        this.price = aNewPrice;
    }
}
