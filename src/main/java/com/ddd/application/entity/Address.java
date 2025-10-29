package com.ddd.application.entity;

public class Address {

    private String street;
    private String cep;
    private String city;

    public Address(String street, String cep, String city) {
        this.street = street;
        this.cep = cep;
        this.city = city;
    }

    public static Address with(final String aStreet, final String anCep, final String anCity) {
        return new Address(aStreet, anCep, anCity);
    }

    public String getStreet() {
        return street;
    }

    public String getCep() {
        return cep;
    }

    public String getCity() {
        return city;
    }
}
