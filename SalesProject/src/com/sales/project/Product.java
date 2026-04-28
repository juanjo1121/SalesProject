package com.sales.project;

/**
 * This class represents a product in the system.
 */
public class Product {

    String id;
    String name;
    double price;

    /**
     * Constructor to initialize product attributes
     */
    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}