package com.sales.project;

/**
 * This class represents a salesman.
 */
public class Salesman {

    String documentType;
    String documentNumber;
    String firstName;
    String lastName;
    double totalSales;

    /**
     * Constructor of Salesman class
     */
    public Salesman(String documentType, String documentNumber, String firstName, String lastName) {
        this.documentType = documentType;
        this.documentNumber = documentNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.totalSales = 0;
    }

    /**
     * Returns a unique key for identifying the salesman
     */
    public String getKey() {
        return documentType + "-" + documentNumber;
    }

    /**
     * Returns full name of the salesman
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }
}