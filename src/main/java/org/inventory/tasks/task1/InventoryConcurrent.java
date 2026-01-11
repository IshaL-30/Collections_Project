package org.inventory.tasks.task1;

import org.inventory.tasks.Product;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InventoryConcurrent {
    Map<Integer, Product> inventory = new ConcurrentHashMap<>();
    Set<String> categories = new HashSet<>();

    int productIdCount = 1;

    public int addInventory(Product product){
        int id = productIdCount++;
        product.setProductId(id);
        inventory.put(id,product);
        categories.add(product.getCategory());
        return id;
    }

    public void updateInventory(int productId, double price, int quantity){
        Product product = inventory.get(productId);
        product.setPrice(price);
        product.setQuantity(quantity);
    }

    public void listInventory(){
        if(inventory == null){
            System.out.println("No Inventory Present");
        }
        System.out.println("\t Product Id \t Name \t Category \t Price \t Quantity");
        assert inventory != null;
        for(Product product: inventory.values()){
            System.out.println(product);
        }
    }
}
