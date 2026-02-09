package com.example.shop;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<Item> items = new ArrayList<>();
    private double discount = 0.0;

    public boolean addItem(String name, double price, int quantity) {
        if (name == null || price < 0 || quantity <=0) {
            return false;
        }
        items.add(new Item(name, price, quantity));
        return true;
    }

    public boolean removeItem(String name) {
        return items.removeIf(item -> item.getName().equals(name));
    }
    public double getTotalPrice() {
        double totalPrice = 0.0;
        for(Item item : items) {
            totalPrice += item.getPrice() * item.getQuantity();
        }
        return totalPrice * (1 - discount);
    }
    public boolean updateQuantity(String name, int quantity) {
        boolean changedQty = false;
         for(Item item : items) {
             if(item.getName().equals(name)) {
                 changedQty = true;
                 item.setQuantity(quantity);
             }
        }
        return changedQty;
    }
    public boolean applyDiscount(double discount) {
        if (discount < 0 || discount > 1) {
            return false;
        }
        this.discount = discount;
        return true;
    }

}
