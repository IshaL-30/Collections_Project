package org.inventory.tasks.task2;

import org.inventory.tasks.Product;
import org.inventory.tasks.task1.InventoryService;
import org.inventory.tasks.task3.GenericUtilityClass;

import java.util.*;

public class SortedInventories {

    InventoryService inventoryService;

    public SortedInventories(InventoryService inventory) {
        this.inventoryService = inventory;
    }

    public void sortInventories (int choice){

        Comparator<Product> comparator;
        switch (choice){
            case 1:
                comparator = new Product.IdComparator();
                break;

            case 2:
                comparator = new Product.NameComparator();
                break;

            case 3:
                comparator = new Product.QuantityComparator();
                break;

            default:
                System.out.println("Invalid Input...");
                return;
        }

//        TreeMap<Product,Product> map = new TreeMap<>(comparator);

//        for(Product product: inventoryService.getAllInventory()){
//            map.put(product,product);
//        }

          // Hard-code
//        List<Product> list =
//                new ArrayList<>(inventoryService.getAllInventory());
//
//        list.sort(comparator);


        // Use of Generics
        List<Product> list = GenericUtilityClass.sortCollection(
                inventoryService.getAllInventory()
                ,comparator);

        System.out.println("\t Product Id \t Name \t Category \t Price \t Quantity");
//        map.values().forEach(System.out::println);

        list.forEach(System.out::println);
    }
}
