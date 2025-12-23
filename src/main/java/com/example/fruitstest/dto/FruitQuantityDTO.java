package com.example.fruitstest.dto;

import java.math.BigDecimal;

public class FruitQuantityDTO {
    private final String fruitName;
    private final int totalQuantity;

    public FruitQuantityDTO(String fruitName, int totalQuantity) {
        this.fruitName = fruitName;
        this.totalQuantity = totalQuantity;
    }

    public String getFruitName() {
        return fruitName;
    }

    public int getTotalQuantity() {
        return totalQuantity;
    }
}
