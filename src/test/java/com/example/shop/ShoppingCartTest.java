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

}