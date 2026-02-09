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

}