package com.example.shop;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {
    @Test
    void addItem_returnsTrue_whenItemIsAdded() {
        ShoppingCart cart = new ShoppingCart();

        boolean result = cart.addItem("T-Shirt", 129.0, 1);

        assertTrue(result);
    }

    @Test
    void removeItem_returnsTrue_whenItemExists() {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("T-Shirt", 129.0, 1);

        boolean result = cart.removeItem("T-Shirt");

        assertTrue(result);
    }
    @Test
    void getTotalPrice_returnsSumOfPrices() {
        ShoppingCart cart = new ShoppingCart();

        cart.addItem("T-Shirt", 129.0, 2);
        cart.addItem("Jeans", 299, 1);

        assertEquals(557, cart.getTotalPrice());
    }
    @Test
    void updateQuantity_returnsTrue_andUpdatesTotalPrice() {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("T-Shirt", 129, 1);

        boolean result = cart.updateQuantity("T-Shirt", 3);

        assertTrue(result);
        assertEquals(387.0, cart.getTotalPrice());
    }
    @Test
    void applyDiscount_returnsTrue_andReducesTotal() {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("T-Shirt", 100.0, 1);
        boolean result = cart.applyDiscount(0.3);
        assertTrue(result);
        assertEquals(70.0, cart.getTotalPrice());
    }

}