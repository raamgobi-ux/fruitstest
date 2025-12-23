package com.example.fruitstest.dto;

import java.math.BigDecimal;

public class FruitPriceDTO {

    private final String fruitName;
    private final BigDecimal totalPrice;

    public FruitPriceDTO(String fruitName, BigDecimal totalPrice) {
        this.fruitName = fruitName;
        this.totalPrice = totalPrice;
    }

    public String getFruitName() {
        return fruitName;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }
}
