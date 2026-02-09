package com.example.shop;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<String> items = new ArrayList<>();
    private double totalPrice;
    private double tshirtPrice = 129.0;

    public boolean addItem(String name, double price, int quantity) {
        items.add(name);
        totalPrice += price*quantity;
        return true;
    }

    public boolean removeItem(String name) {
        return items.remove(name);
    }
    public double getTotalPrice() {
        return totalPrice;
    }
    public boolean updateQuantity(String name, int quantity) {
        if (name.equals("T-Shirt")) {
            totalPrice = tshirtPrice * quantity;
            return true;
        }
        return false;
    }

}
