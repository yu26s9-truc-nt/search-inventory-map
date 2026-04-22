package com.pluralsight;

import java.util.ArrayList;
import java.util.Comparator;
import java.io.*;

import com.pluralsight.models.*;
import com.pluralsight.ui.Console;

public class StoreApp {
    public static void importProducts(Inventory inventory) {
        try {
            FileReader fr = new FileReader("inventory.csv");
            BufferedReader br = new BufferedReader(fr);

            String line;
            while ((line = br.readLine()) != null) {
                String[] productDetails = line.split("\\|");
                int id = Integer.parseInt(productDetails[0]);
                String name = productDetails[1];
                float price = Float.parseFloat(productDetails[2]);
                Product product = new Product(id, name, price);
                inventory.addProduct(product);
            }

            br.close();
            fr.close();
        } catch (Exception e) {
            System.out.println("Error importing products: " + e.getMessage());
        }
    }

    public static void displayProducts(ArrayList<Product> products) {
        products.sort(Comparator.comparing(Product::getName));
        for (Product product : products) {
            System.out.println(product);
        }
    }

    public static void listAllProducts(Inventory inventory) {
        displayProducts(inventory.getProducts());
    }

    public static void searchProductById(Inventory inventory) {
        int id = Console.promptForInt("Enter product id: ");
        Product product = inventory.getProductById(id);
        if (product != null) {
            System.out.println(product);
        } else {
            System.out.println("Product with id " + id + " not found.");
        }
    }

    public static void filterProductsWithinPriceRange(Inventory inventory) {
        float minPrice = Console.promptForFloat("Enter minimum price: ");
        float maxPrice = Console.promptForFloat("Enter maximum price: ");
        ArrayList<Product> products = inventory.getProductsWithinPriceRange(minPrice, maxPrice);
        if (products.size() > 0) {
            displayProducts(products);
        } else {
            System.out.println("No products found within the specified price range.");
        }
    }

    public static void addNewProduct(Inventory inventory) {
        int id = Console.promptForInt("Enter product id: ");
        String name = Console.promptForString("Enter product name: ");
        float price = Console.promptForFloat("Enter product price: ");
        Product product = new Product(id, name, price);
        inventory.addProduct(product);
    }

    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        importProducts(inventory);

        System.out.println("What do you want to do?");
        System.out.println("    1. List all products");
        System.out.println("    2. Lookup a product by its id");
        System.out.println("    3. Find all products within a price range");
        System.out.println("    4. Add a new product");
        System.out.println("    5. Quit the application");
        boolean continueSearch = false;
        int option = 5;
        while (true) {
            if (!continueSearch) {
                option = Console.promptForInt("Enter command: ", 1, 5);
            }
            switch (option) {
                case 1:
                    listAllProducts(inventory);
                    break;
                case 2:
                    searchProductById(inventory);
                    continueSearch = Console.promptForYesNo("Do you want to search again (yes/no)? ");
                    break;
                case 3:
                    filterProductsWithinPriceRange(inventory);
                    continueSearch = Console.promptForYesNo("Do you want to search again (yes/no)? ");
                    break;
                case 4:
                    addNewProduct(inventory);
                    break;
                case 5:
                    System.out.println("Good bye!");
                    return;
            }
            System.out.println("--------------------------------");
        }    
    }
}
