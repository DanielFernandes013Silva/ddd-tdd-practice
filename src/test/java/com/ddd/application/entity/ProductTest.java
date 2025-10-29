package com.ddd.application.entity;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ProductTest {

    @Test
    public void givenAInvalidId_whenCallsCreateProduct_thenThrowException(){
        final var expectedName = "Product";
        final var expectedPrice = 100.0;
        final var expectedErrorMessage = "'id' must not be null or empty";

        final var actualException = assertThrows(IllegalArgumentException.class, () -> Product.newProduct(null, expectedName, BigDecimal.valueOf(expectedPrice)));
        assertEquals(expectedErrorMessage, actualException.getMessage());
    }

    @Test
    public void givenANullName_whenCallsCreateProduct_thenThrowException(){
        final var expectedId = UUID.randomUUID().toString();
        final var expectedPrice = 100.0;
        final var expectedErrorMessage = "'name' must not be null or empty";

        final var actualException =
                assertThrows(IllegalArgumentException.class, () -> Product.newProduct(expectedId, null, BigDecimal.valueOf(expectedPrice)));
        assertEquals(expectedErrorMessage, actualException.getMessage());
    }

    @Test
    public void givenAInvalidPrice_whenCallsCreateProduct_thenThrowException(){
        final var expectedName = "Product";
        final var expectedId = UUID.randomUUID().toString();
        final var expectedPrice = 0;
        final var expectedErrorMessage = "'price' must be greater than zero";

        final var actualException =
                assertThrows(IllegalArgumentException.class, () -> Product.newProduct(expectedId, expectedName, BigDecimal.valueOf(expectedPrice)));
        assertEquals(expectedErrorMessage, actualException.getMessage());
    }

    @Test
    public void givenAValidName_whenCallsChangeName_thenReturnProductWithChangedName(){
        final var expectedName = "Product";
        final var expectedId = UUID.randomUUID().toString();
        final var expectedPrice = 110;

        final var aProduct =
                Product.newProduct(expectedId, "Produ", BigDecimal.valueOf(expectedPrice));

        final var actualProduct = aProduct.changeName(expectedName);

        assertEquals(expectedName, actualProduct.getName());
    }
}
