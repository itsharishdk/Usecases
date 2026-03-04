package com.example.cart;


import java.util.*;
 
public class shoppingCart {
 
    class Product {
        String id;
        String name;
        double price;
 
        Product(String id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }
 
        @Override
        public String toString() {
            return name + " (" + id + ", ₹" + price + ")";
        }
 
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Product)) return false;
            Product p = (Product) o;
            return this.id.equals(p.id);
        }
 
        @Override
        public int hashCode() {
            return id.hashCode();
        }
    }
 
    class CartItem {
        Product product;
        int quantity;
 
        CartItem(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }
 
        @Override
        public String toString() {
            return product.name + " x " + quantity + " = ₹" + (product.price * quantity);
        }
    }
 
    Map<Product, Integer> cartMap = new HashMap<>();
    List<CartItem> cartList = new ArrayList<>();
 
    public void addProduct(String id, String name, double price, int qty) {
        Product p = new Product(id, name, price);
 
        cartMap.put(p, cartMap.getOrDefault(p, 0) + qty);
 
        boolean found = false;
        for (CartItem item : cartList) {
            if (item.product.equals(p)) {
                item.quantity += qty;
                found = true;
                break;
            }
        }
        if (!found) {
            cartList.add(new CartItem(p, qty));
        }
    }
 
    public void updateQuantity(String id, int newQty) {
        for (CartItem item : cartList) {
            if (item.product.id.equals(id)) {
                item.quantity = newQty;
                cartMap.put(item.product, newQty);
                break;
            }
        }
    }
 
    public double calculateTotal() {
        double total = 0;
        for (CartItem item : cartList) {
            total += item.product.price * item.quantity;
        }
        return total;
    }
 
    public void displayCart() {
        System.out.println("\n--- Shopping Cart ---");
        for (CartItem item : cartList) {
            System.out.println(item);
        }
        System.out.println("Total: ₹" + calculateTotal());
    }
 
    public static void main(String[] args) {
        shoppingCart cartSys = new shoppingCart();
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Enter number of products to add: ");
        int n = sc.nextInt();
        sc.nextLine();
 
        for (int i = 0; i < n; i++) {
            System.out.print("Enter Product ID: ");
            String id = sc.nextLine();
            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Product Price: ");
            double price = sc.nextDouble();
            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();
            sc.nextLine();
 
            cartSys.addProduct(id, name, price, qty);
        }
        cartSys.displayCart();
 
        System.out.print("\nEnter Product ID to update quantity: ");
        String updateId = sc.nextLine();
        System.out.print("Enter new quantity: ");
        int newQty = sc.nextInt();
 
        cartSys.updateQuantity(updateId, newQty);
 
        cartSys.displayCart();
 
        sc.close();
    }
}
 
 