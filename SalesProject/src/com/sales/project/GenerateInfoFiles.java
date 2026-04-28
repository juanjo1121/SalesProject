package com.sales.project;

import java.io.*;
import java.util.Random;

/**
 * This class generates test files for the application.
 */
public class GenerateInfoFiles {

    static Random random = new Random();

    public static void main(String[] args) {

        try {
            // Create data folder if it does not exist
            new File("data").mkdir();

            createProductsFile(10);
            createSalesmanFile(5);

         // Generate multiple sales files per salesman
            for (int i = 1; i <= 5; i++) {

                // Each salesman will have 2 or 3 files
                int filesPerSalesman = random.nextInt(2) + 2;

                for (int j = 1; j <= filesPerSalesman; j++) {
                    createSalesFile(10, i, j);
                }
            }

            System.out.println("Files generated successfully");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Creates a file with random products
     */
    public static void createProductsFile(int count) throws IOException {

        BufferedWriter writer = new BufferedWriter(new FileWriter("data/products.txt"));

        for (int i = 1; i <= count; i++) {
            writer.write("P" + i + ";Product" + i + ";" + (random.nextInt(100) + 10));
            writer.newLine();
        }

        writer.close();
    }

    /**
     * Creates a file with salesman information
     */
    public static void createSalesmanFile(int count) throws IOException {

        BufferedWriter writer = new BufferedWriter(new FileWriter("data/salesmen.txt"));

        for (int i = 1; i <= count; i++) {
            writer.write("CC;" + i + ";Name" + i + ";LastName" + i);
            writer.newLine();
        }

        writer.close();
    }
    /**
     * Creates multiple sales files per salesman
     */
    public static void createSalesFile(int salesCount, int id, int fileNumber) throws IOException {

        BufferedWriter writer = new BufferedWriter(
                new FileWriter("data/sales_" + id + "_" + fileNumber + ".txt")
        );

        // First line: salesman info
        writer.write("CC;" + id);
        writer.newLine();

        // Generate random sales
        for (int i = 0; i < salesCount; i++) {
            int productId = random.nextInt(10) + 1;
            int quantity = random.nextInt(5) + 1;

            writer.write("P" + productId + ";" + quantity);
            writer.newLine();
        }

        writer.close();
    }
  
}