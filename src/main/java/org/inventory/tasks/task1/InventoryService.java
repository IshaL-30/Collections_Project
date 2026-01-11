package org.inventory.tasks.task1;

import org.inventory.tasks.Product;

import java.util.*;

public class InventoryService {
    Scanner il = new Scanner(System.in);
//    Map<Integer, Product> inventory = new HashMap<>();

    Map<Integer, Product> inventory = new TreeMap<>();
    Set<String> categories = new HashSet<>();

    int productIdCount = 1;

    public int addInventory(Product product){
        int id = productIdCount++;
        product.setProductId(id);
        inventory.put(id,product);
        categories.add(product.getCategory());
        return id;
    }

    public boolean removeInventory(int productId){
        if(validate(productId)){
            return false;
        }
        Product product = inventory.get(productId);
        System.out.println("Are you sure you want to remove this product?\n Product Details: "+product+ "\n YES or NO");
        String ans = il.next();
        if(ans.equals("YES")){
            Product p = inventory.remove(productId);
            System.out.println(p);
            resetCategories();
            return true;
        }
        else {
            return false;
        }
    }

    public boolean updateInventory(int productId){
        if(validate(productId)){
            return false;
        }

        System.out.print("Enter new price: ");
        double price = il.nextDouble();

        System.out.print("Enter new quantity: ");
        int quantity = il.nextInt();

        Product product = inventory.get(productId);
        product.setPrice(price);
        product.setQuantity(quantity);
        return true;
    }

    public Product searchInventory(int productId){
        if (validate(productId)) {
            return null;
        }
        return inventory.get(productId);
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

    public void listCategories(){
        if(categories.isEmpty()){
            System.out.println("No Categories Available");
            return;
        }
        System.out.println("== Unique Categories == \n - ");

        categories.forEach(System.out::println);
    }

    public Collection<Product> getAllInventory(){
        return inventory.values();
    }

    private void resetCategories(){
        categories.clear();
        for(Product product: inventory.values()){
            categories.add(product.getCategory());
        }
    }

    public boolean validate(int productId){
        return !inventory.containsKey(productId);
    }
}
