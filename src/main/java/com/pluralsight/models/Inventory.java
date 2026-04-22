package com.pluralsight.models;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;

public class Inventory {
    private HashMap<Integer, Product> products;
    private String filePath;

    public Inventory(String filePath) {
        this.products = new HashMap<>();
        this.filePath = filePath;
        this.importProducts();
    }

    public void importProducts() {
        try {
            FileReader fr = new FileReader(this.filePath);
            BufferedReader br = new BufferedReader(fr);

            String line;
            while ((line = br.readLine()) != null) {
                String[] productDetails = line.split("\\|");
                int id = Integer.parseInt(productDetails[0]);
                String name = productDetails[1];
                float price = Float.parseFloat(productDetails[2]);
                Product product = new Product(id, name, price);
                this.addProduct(product);
            }

            br.close();
            fr.close();
        } catch (Exception e) {
            System.out.println("Error importing products: " + e.getMessage());
        }
    }

    public void addProduct(Product product) {
        if (this.products.containsKey(product.getId())) {
            System.out.println("Product with id " + product.getId() + " already exists. Skipping.");
            return;
        }
        this.products.put(product.getId(), product);
        System.out.println("Product added successfully");
    }

    public ArrayList<Product> getProducts() {
        return new ArrayList<>(this.products.values());
    }

    public Product getProductById(int id) {
        return this.products.get(id);
    }

    public ArrayList<Product> getProductsWithinPriceRange(float minPrice, float maxPrice) {
        ArrayList<Product> filteredProducts = new ArrayList<>();
        for (Product product : products.values()) {
            if (product.getPrice() >= minPrice && product.getPrice() <= maxPrice) {
                filteredProducts.add(product);
            }
        }
        return filteredProducts;
    }
}
