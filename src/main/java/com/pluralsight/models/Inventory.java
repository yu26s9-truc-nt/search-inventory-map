package com.pluralsight.models;

import java.util.*;

public class Inventory {
    private HashMap<Integer, Product> products;

    public Inventory() {
        this.products = new HashMap<>();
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
