package com.ddd.application.service;

import com.ddd.application.entity.Product;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductServiceTest {
    
    @Test
    public void givenValidANewPrice_whenCallsChangePricesAllProducts_thenChangedAllPrice() {

        final var expectedId = UUID.randomUUID().toString();
        final var expectedName = "Product Name";
        final var expectedPrice = BigDecimal.valueOf(1000);
        final var aOneProduct = Product.newProduct(expectedId, expectedName, expectedPrice);
        final var aSecondProduct= Product.newProduct(expectedId, expectedName, expectedPrice);
        final var expectedANewPrice = BigDecimal.valueOf(2000);

        final var expectedAllProducts = List.of(aOneProduct, aSecondProduct);

        ProductService.increasePrice(expectedAllProducts, expectedANewPrice);

        assertEquals(expectedANewPrice, expectedAllProducts.get(0).getPrice());
        assertEquals(expectedANewPrice, expectedAllProducts.get(1).getPrice());
    }
}
