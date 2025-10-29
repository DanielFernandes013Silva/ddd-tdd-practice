package com.ddd.application.entity;

public class Customer {

    private String id;
    private String name;
    private Address address;
    private Boolean active;

    public Customer(final String id, final String name, final Address address, final Boolean active) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.active = active;
        validate();
    }

    public static Customer with(final String anId, final String aName, final Address anAddress, final Boolean aActive) {
        return new Customer(anId, aName, anAddress,  aActive);
    }

    public Customer changeName(final String aNewName) {
        return new Customer(this.id, this.name = aNewName, this.address, this.active);
    }

    public Customer activate() {
        return Customer.with(
                this.id,
                this.name,
                this.address,
                this.active = true
        );
    }

    public Customer deactivate() {
        return Customer.with(
                this.id,
                this.name,
                this.address,
                this.active = false
        );
    }

    private void validate() {

        if (this.id == null || this.id.isEmpty()) {
            throw new IllegalArgumentException("'id' should not be null or empty");
        }

        if (this.name == null || this.name.isBlank() || this.name.length() < 3 || this.name.length() > 255) {
            throw new RuntimeException("'name' should be null or between 3 and 255 characters");
        }

        if (this.address == null || this.address.getStreet().isEmpty()) {
            throw new IllegalArgumentException("'street' should not be null or empty");
        }
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        return address;
    }

    public Boolean getActive() {
        return active;
    }
}
