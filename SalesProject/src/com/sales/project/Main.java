package com.sales.project;

import java.io.*;
import java.util.*;

/**
 * Main class that reads files and generates reports.
 */
public class Main {

    public static void main(String[] args) {

        try {
            // Create output folder
            new File("output").mkdir();

            Map<String, Product> products = loadProducts("data/products.txt");
            Map<String, Salesman> salesmen = loadSalesmen("data/salesmen.txt");

            Map<String, Integer> productSales = new HashMap<>();

            File folder = new File("data");

            File[] files = folder.listFiles((dir, name) ->
            name.startsWith("sales_") && name.endsWith(".txt")
    );

            if (files != null) {
                for (File file : files) {
                    processSalesFile(file, products, salesmen, productSales);
                }
            }

            generateSalesmenReport(salesmen);
            generateProductsReport(products, productSales);

            System.out.println("Reports generated successfully");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Loads products from file
     */
    public static Map<String, Product> loadProducts(String path) throws IOException {

        Map<String, Product> products = new HashMap<>();
        BufferedReader reader = new BufferedReader(new FileReader(path));

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(";");

            if (data.length != 3) continue;

            products.put(data[0], new Product(
                    data[0],
                    data[1],
                    Double.parseDouble(data[2])
            ));
        }

        reader.close();
        return products;
    }

    /**
     * Loads salesmen from file
     */
    public static Map<String, Salesman> loadSalesmen(String path) throws IOException {

        Map<String, Salesman> salesmen = new HashMap<>();
        BufferedReader reader = new BufferedReader(new FileReader(path));

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(";");

            if (data.length != 4) continue;

            Salesman s = new Salesman(data[0], data[1], data[2], data[3]);
            salesmen.put(s.getKey(), s);
        }

        reader.close();
        return salesmen;
    }

    /**
     * Processes each sales file
     */
    public static void processSalesFile(File file,
                                        Map<String, Product> products,
                                        Map<String, Salesman> salesmen,
                                        Map<String, Integer> productSales) throws IOException {

        BufferedReader reader = new BufferedReader(new FileReader(file));

     // Read first line (salesman information)
        String line = reader.readLine();

        // Validate if file is empty
        if (line == null) {
            System.out.println("Error: empty file -> " + file.getName());
            reader.close();
            return;
        }

        // Split data
        String[] salesmanData = line.split(";");

        // Validate correct format (must have 2 values: type and number)
        if (salesmanData.length != 2) {
            System.out.println("Error: invalid salesman format in file -> " + file.getName());
            reader.close();
            return;
        }

        String key = salesmanData[0] + "-" + salesmanData[1];

     // Validate if salesman exists
     if (!salesmen.containsKey(key)) {
         System.out.println("Error: salesman not found -> " + key + " in file " + file.getName());
         reader.close();
         return;
     }

     Salesman salesman = salesmen.get(key);

        if (salesman == null) {
            reader.close();
            return;
        }

        while ((line = reader.readLine()) != null) {

        	String[] data = line.split(";");

        	// Validate correct format (must have at least productId and quantity)
        	if (data.length < 2) {
        	    System.out.println("Error: invalid format in file -> " + file.getName() + " | line: " + line);
        	    continue;
        	}

            String productId = data[0];
            int quantity;

            try {
                quantity = Integer.parseInt(data[1]);
            } catch (NumberFormatException e) {
                System.out.println("Error: invalid number -> " + data[1] + " in file " + file.getName());
                continue;
            }
            
         // Validate negative quantity
            if (quantity < 0) {
                System.out.println("Error: negative quantity -> " + quantity + " in file " + file.getName());
                continue;
            }

         // Validate if product exists
            if (!products.containsKey(productId)) {
                System.out.println("Error: invalid product ID -> " + productId + " in file " + file.getName());
                continue;
            }
            

            Product product = products.get(productId);

            // Calculate total sales
            salesman.totalSales += product.price * quantity;

            // Count product sales
            productSales.put(productId,
                    productSales.getOrDefault(productId, 0) + quantity);
        }

        reader.close();
    }

    /**
     * Generates salesmen report sorted by total sales
     */
    public static void generateSalesmenReport(Map<String, Salesman> salesmen) throws IOException {

        List<Salesman> list = new ArrayList<>(salesmen.values());

        list.sort((a, b) -> Double.compare(b.totalSales, a.totalSales));

        BufferedWriter writer = new BufferedWriter(new FileWriter("output/salesmen_report.csv"));

        for (Salesman s : list) {
            writer.write(s.getFullName() + ";" + s.totalSales);
            writer.newLine();
        }

        writer.close();
    }

    /**
     * Generates products report sorted by quantity sold
     */
    public static void generateProductsReport(Map<String, Product> products,
                                              Map<String, Integer> productSales) throws IOException {

        List<String> ids = new ArrayList<>(productSales.keySet());

        ids.sort((a, b) -> productSales.get(b) - productSales.get(a));

        BufferedWriter writer = new BufferedWriter(new FileWriter("output/products_report.csv"));

        for (String id : ids) {
            Product p = products.get(id);
            writer.write(p.name + ";" + p.price);
            writer.newLine();
        }

        writer.close();
    }
}