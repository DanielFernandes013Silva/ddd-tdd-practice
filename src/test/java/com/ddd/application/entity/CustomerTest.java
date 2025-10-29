package com.ddd.application.entity;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CustomerTest {

    @Test
    public void givenAInvalidId_whenCallsCreateCustomer_thenShouldReturnException(){
        final var expectedName = "Customer";
        final var expectedErrorMessage = "'id' should not be null or empty";
        final var expectedAddress = Address.with("RUA TESTE", "1234-464", "SAO PAULO");
        final var expectedActive = true;
        final var actualException =
                assertThrows(IllegalArgumentException.class,
                        () -> Customer.with(null, expectedName, expectedAddress, expectedActive));

        assertEquals(expectedErrorMessage, actualException.getMessage());
    }

    @Test
    public void givenAInvalidName_whenCallsCreateCustomer_thenShouldReturnException(){
        final var expectedAnId = UUID.randomUUID().toString();
        final var expectedErrorMessage = "'name' should be null or between 3 and 255 characters";
        final var expectedAddress = Address.with("RUA TESTE", "1234-464", "SAO PAULO");
        final var expectedActive = true;

        final var actualException =
                assertThrows(RuntimeException.class,
                        () -> Customer.with(expectedAnId, null, expectedAddress, expectedActive));

        assertEquals(expectedErrorMessage, actualException.getMessage());
    }

    @Test
    public void givenAValidName_whenChangeNameWithInvalid_thenShouldReturnException(){
        final var expectedAnId = UUID.randomUUID().toString();
        final var expectedName = "Customer";
        final var expectedErrorMessage = "'name' should be null or between 3 and 255 characters";
        final var expectedAddress = Address.with("RUA TESTE", "1234-464", "SAO PAULO");
        final var expectedActive = true;

        final var aCustomer = Customer.with(expectedAnId, expectedName, expectedAddress, expectedActive);

        final var actualException =
                assertThrows(RuntimeException.class, () -> aCustomer.changeName(null));

        assertEquals(expectedErrorMessage, actualException.getMessage());
    }

    @Test
    public void givenAValidName_whenChangeNameWithValidName_thenShouldChangedName(){
        final var expectedAnId = UUID.randomUUID().toString();
        final var expectedName = "Customer";
        final var expectedAddress = Address.with("RUA TESTE", "1234-464", "SAO PAULO");
        final var expectedActive = true;

        final var aCustomer = Customer.with(expectedAnId, "Cust", expectedAddress, expectedActive);

        final var actualCustomer = aCustomer.changeName(expectedName);

        assertEquals(expectedAnId, actualCustomer.getId());
        assertEquals(expectedName, actualCustomer.getName());
        assertEquals(expectedAddress, actualCustomer.getAddress());
    }

    @Test
    public void givenAInactiveCustomer_whenCallsActivate_thenShouldReturnCustomerActivated(){
        final var expectedAnId = UUID.randomUUID().toString();
        final var expectedName = "Customer";
        final var expectedAddress = Address.with("RUA TESTE", "1234-464", "SAO PAULO");
        final var expectedActive = true;

        final var aCustomer = Customer.with(expectedAnId, expectedName, expectedAddress, false);

        final var actualCustomer = aCustomer.activate();

        assertEquals(expectedAnId, actualCustomer.getId());
        assertEquals(expectedName, actualCustomer.getName());
        assertEquals(expectedAddress, actualCustomer.getAddress());
        assertEquals(expectedActive, actualCustomer.getActive());
    }

    @Test
    public void givenAActiveCustomer_whenCallsDeactivate_thenShouldReturnCustomerDeactivated(){
        final var expectedAnId = UUID.randomUUID().toString();
        final var expectedName = "Customer";
        final var expectedAddress = Address.with("RUA TESTE", "1234-464", "SAO PAULO");
        final var expectedActive = false;

        final var aCustomer = Customer.with(expectedAnId, expectedName, expectedAddress, true);

        final var actualCustomer = aCustomer.deactivate();

        assertEquals(expectedAnId, actualCustomer.getId());
        assertEquals(expectedName, actualCustomer.getName());
        assertEquals(expectedAddress, actualCustomer.getAddress());
        assertEquals(expectedActive, actualCustomer.getActive());
    }
}
