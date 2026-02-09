package com.example.shop;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<String> items = new ArrayList<>();
    private double totalPrice;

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

}
