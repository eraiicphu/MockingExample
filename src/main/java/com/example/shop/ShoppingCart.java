package com.example.shop;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<String> items = new ArrayList<>();

    public boolean addItem(String name, double price, int quantity) {
        items.add(name);
        return true;
    }

    public boolean removeItem(String name) {
        return items.remove(name);
    }

}
