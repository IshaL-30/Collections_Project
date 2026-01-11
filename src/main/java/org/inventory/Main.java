package org.inventory;

import org.inventory.tasks.Product;
import org.inventory.tasks.task1.InventoryService;
import org.inventory.tasks.task1.MainConcurrent;
import org.inventory.tasks.task2.SortedInventories;

import java.util.*;


public class Main {

    static void main() throws InterruptedException {

        InventoryService inventory = new InventoryService();
        SortedInventories sorted = new SortedInventories(inventory);
        Scanner il = new Scanner(System.in);

        inventory.addInventory(new Product("Laptop", "Electronics", 10000, 20));
        inventory.addInventory(new Product("Jacket", "Clothes", 2000, 40));
        inventory.addInventory(new Product("Car", "Vehicle", 1400000, 5));
        inventory.addInventory(new Product("Phone", "Electronics", 16000, 10));

        while (true) {
            System.out.println("\n===== Inventory Management Menu =====");
            System.out.println("1. Add Inventory");
            System.out.println("2. Search Inventory");
            System.out.println("3. Update Inventory");
            System.out.println("4. Remove Inventory");
            System.out.println("5. List All Inventories");
            System.out.println("6. List Categories");
            System.out.println("7. ConcurrentHashMap Working");
            System.out.println("8. TreeMap Sorting");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            int choice = il.nextInt();
            il.nextLine();

            switch (choice) {

                case 1: // Add Product
                    System.out.print("Enter product name: ");
                    String name = il.nextLine();

                    System.out.print("Enter category: ");
                    String category = il.nextLine();

                    System.out.print("Enter price: ");
                    double price = il.nextDouble();

                    System.out.print("Enter quantity: ");
                    int quantity = il.nextInt();

                    Product product = new Product(name, category, price, quantity);
                    int id = inventory.addInventory(product);

                    System.out.println("Inventory added with ID: " + id);
                    break;

                case 2: // Search Product
                    System.out.print("Enter inventory ID to search: ");
                    int searchId = il.nextInt();

                    Product found = inventory.searchInventory(searchId);
                    if (found == null) {
                        System.out.println("Sorry... Inventory not found...");
                    } else {
                        System.out.println(found);
                    }
                    break;

                case 3: // Update Product
                    System.out.print("Enter inventory ID to update: ");
                    int productId = il.nextInt();

                    boolean updated = inventory.updateInventory(productId);
                    if (updated) {
                        System.out.println("Inventory updated successfully.");
                    } else {
                        System.out.println("Sorry... Inventory not found.");
                    }
                    break;

                case 4: // Remove Product
                    System.out.print("Enter inventory ID to remove: ");
                    int removeId = il.nextInt();

                    boolean isRemoved = inventory.removeInventory(removeId);
                    if (!isRemoved) {
                        System.out.println("Inventory not found.. ");
                    } else {
                        System.out.println("Inventory removed successfully!!");
                    }
                    break;

                case 5: // List Products
                    System.out.println("\n=== Inventory List ===");
                    inventory.listInventory();
                    break;

                case 6:
                    inventory.listCategories();
                    break;

                case 7:
                    MainConcurrent.startConcurrent();
                    break;

                case 8:
                    System.out.println("------Sorting Menu------");
                    System.out.println(" 1. Sort By Id");
                    System.out.println(" 2. Sort By Name");
                    System.out.println(" 3. Sort By Quantity");
                    System.out.println("Enter Your Choice... ");
                    int n = il.nextInt();

                    sorted.sortInventories(n);
                    break;

                case 9:
                    System.out.println("Exiting Inventory System...");
                    il.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}

