/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.lab05;

import java.util.Scanner;

/**
 *
 * @author ahmed-khalil-omrani
 */
public class Lab05 {

    public static int menu(Scanner scanner) {
        int choice;

        System.out.println("\n=== Household Appliance Store Menu ===");

        System.out.println("1. Add a product");
        System.out.println("2. Modify the quantity of a product");
        System.out.println("3. Display the list of products");
        System.out.println("4. Search for a product by reference");
        System.out.println("5. Exit the program");
        System.out.print("Enter your choice: ");
        choice = scanner.nextInt();
        return choice;

    }

    public static void init(Store store) {
        
        store.addProduct(new Oven("Bosch", 2500, 1500, 50.0, 250.0,
                101, "Built-in Electric Oven", 450.0, 10, "Multifunction convection oven"));
        store.addProduct(new Oven("Samsung", 2800, 1800, 40.0, 275.0,
                102, "Dual Cook Oven", 620.0, 5, "No description"));


        store.addProduct(new Microwave("LG", 28.5, 25.0, 900,
                201, "Smart Inverter Microwave", 180.0, 15, "Even heating technology"));
        store.addProduct(new Microwave("Whirlpool", 24.5, 20.0, 800,
                202, "Solo Microwave", 110.0, 8, "No description"));
    }

    private static void addProductMenu(Scanner scanner, Store store) {
        System.out.println("Choose product type: 1. Oven | 2. Microwave");
        System.out.print("Type: ");
        int type = scanner.nextInt();
        scanner.nextLine();

        if (type != 1 && type != 2) {
            System.out.println("Invalid product type.");
            return;
        }

        System.out.print("Reference: ");
        int reference = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Sales price (excluding tax): ");
        double salesPrice = scanner.nextDouble();

        System.out.print("Quantity in stock: ");
        int quantityInStock = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Description (leave empty for default): ");
        String inputDesc = scanner.nextLine();
        String description = inputDesc.trim().isEmpty() ? "No description" : inputDesc;

        System.out.print("Brand: ");
        String brand = scanner.nextLine();

        Product product;

        if (type == 1) {
            System.out.print("Power (watts): ");
            int power = scanner.nextInt();

            System.out.print("Grill power (watts): ");
            int grillPower = scanner.nextInt();

            System.out.print("Minimum temperature: ");
            double minTemp = scanner.nextDouble();

            System.out.print("Maximum temperature: ");
            double maxTemp = scanner.nextDouble();
            scanner.nextLine();

            product = new Oven(brand, power, grillPower, minTemp, maxTemp,
                    reference, name, salesPrice, quantityInStock, description);
        } else {
            System.out.print("Tray diameter: ");
            double trayDiameter = scanner.nextDouble();

            System.out.print("Capacity (liters): ");
            double capacity = scanner.nextDouble();

            System.out.print("Power (watts): ");
            int power = scanner.nextInt();
            scanner.nextLine();

            product = new Microwave(brand, trayDiameter, capacity, power,
                    reference, name, salesPrice, quantityInStock, description);
        }

        store.addProduct(product);
        System.out.println("Product added! Price including tax: "
                + String.format("%.2f", product.calculateSalesPriceIncludingTax()));
    }

    public static void interpreter(int choice, Store store, Scanner scanner) {
        switch (choice) {

            case 1:

                addProductMenu(scanner, store);
                break;
            case 2:

                System.out.print("Enter product reference: ");
                int modRef = scanner.nextInt();
                Product productToModify = store.searchProductByReference(modRef);

                if (productToModify != null) {
                    System.out.print("Enter new quantity in stock: ");
                    int newQty = scanner.nextInt();
                    scanner.nextLine();
                    store.modifyStockQuantity(productToModify, newQty);
                    System.out.println("Stock quantity updated successfully.");
                } else {
                    scanner.nextLine();
                    System.out.println("No product found with reference " + modRef + ".");
                }
                break;
            case 3:

                store.displayProducts();
                break;

            case 4:

                System.out.print("Enter product reference to search: ");
                int searchRef = scanner.nextInt();
                scanner.nextLine();

                Product found = store.searchProductByReference(searchRef);
                if (found != null) {
                    System.out.println("Product found: " + found);
                } else {
                    System.out.println("No product found with reference " + searchRef + ".");
                }
                break;

            case 5:
                System.out.println("Exiting the program. Goodbye!");

                return;

            default:
                System.out.println("Invalid choice. Please enter a number between 1 and 5.");
        }

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Store store = new Store();
        init(store);
        int choice;
        do {
            choice = menu(scanner);
            interpreter(choice, store, scanner);

        } while (choice != 5);
        scanner.close();

    }
}
