package org.inventory.tasks.task1;

import org.inventory.tasks.Product;

class InventoryManager implements Runnable{

    InventoryConcurrent inventoryConcurrent;
    Product product;

    public InventoryManager(InventoryConcurrent inventoryConcurrent, Product product){
        this.inventoryConcurrent = inventoryConcurrent;
        this.product = product;
    }
    @Override
    public void run() {
        int id = inventoryConcurrent.addInventory(product);

        inventoryConcurrent.updateInventory(id, product.getPrice() + 500, product.getQuantity() + 5);

        System.out.println( Thread.currentThread().getName() + " added/updated product ID: " + id);
    }
}

public class MainConcurrent {
    public static void startConcurrent() throws InterruptedException{
        InventoryConcurrent inventoryConcurrent = new InventoryConcurrent();

        Thread t1 = new Thread(new InventoryManager(inventoryConcurrent, new Product("Laptop", "Electronics", 10000, 20)), "Thread - 1");

        Thread t2 = new Thread(new InventoryManager(inventoryConcurrent, new Product("Jacket", "Clothes", 2000, 40)),"Thread - 2");

        Thread t3 = new Thread(new InventoryManager(inventoryConcurrent, new Product("Car", "Vehicle", 1400000, 5)), "Thread - 3");

        Thread t4 = new Thread(new InventoryManager(inventoryConcurrent, new Product("Phone", "Electronics", 16000, 10)), "Thread - 4");

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();

        System.out.println("\n=== Final Inventory ===");
        inventoryConcurrent.listInventory();
    }
}
