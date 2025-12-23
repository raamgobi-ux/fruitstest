package com.example.fruitstest.model;

import java.math.BigDecimal;

public class FruitBasket {
    private final String fruitName;
    private final int quantity;
    private final BigDecimal fruitPrice;

    public FruitBasket(String fruitName, int quantity, BigDecimal fruitPrice) {
        this.fruitName = fruitName;
        this.quantity = quantity;
        this.fruitPrice = fruitPrice;
    }

    public String getFruitName() {
        return fruitName;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getFruitPrice() {
        return fruitPrice;
    }
}
