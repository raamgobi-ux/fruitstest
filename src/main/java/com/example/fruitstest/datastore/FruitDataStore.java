package com.example.fruitstest.datastore;

import com.example.fruitstest.model.FruitBasket;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class FruitDataStore {

    private final List<FruitBasket> fruits = List.of(
            new FruitBasket("apple", 10, new BigDecimal("9.99")),
            new FruitBasket("banana", 20, new BigDecimal("19.99")),
            new FruitBasket("orange", 10, new BigDecimal("29.99")),
            new FruitBasket("watermelon", 10, new BigDecimal("29.99")),
            new FruitBasket("papaya", 20, new BigDecimal("9.99")),
            new FruitBasket("apple", 10, new BigDecimal("9.99")),
            new FruitBasket("banana", 10, new BigDecimal("19.99")),
            new FruitBasket("apple", 20, new BigDecimal("9.99"))
    );

    public List<FruitBasket> getFruits() {

        return fruits;
    }
}
