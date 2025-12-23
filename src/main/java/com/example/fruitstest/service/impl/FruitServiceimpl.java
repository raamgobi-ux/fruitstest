package com.example.fruitstest.service.impl;

import com.example.fruitstest.datastore.FruitDataStore;
import com.example.fruitstest.dto.FruitPriceDTO;
import com.example.fruitstest.dto.FruitQuantityDTO;
import com.example.fruitstest.exception.FruitTypeNotFoundException;
import com.example.fruitstest.model.FruitBasket;
import com.example.fruitstest.service.FruitService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class FruitServiceimpl implements FruitService {
    private final List<FruitBasket> fruits;

    public FruitServiceimpl(FruitDataStore datastore) {
        this.fruits = datastore.getFruits();
    }

    @Override
    public FruitPriceDTO getTotalFruitPrice(String fruitName) {
        BigDecimal totalPrice = fruits.stream().filter(f -> f.getFruitName().equalsIgnoreCase(fruitName))
                .map(FruitBasket::getFruitPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if(totalPrice.compareTo(BigDecimal.ZERO) == 0) {
            throw new FruitTypeNotFoundException(fruitName);
        }

        return new FruitPriceDTO(fruitName, totalPrice);
    }

    @Override
    public FruitQuantityDTO getTotalFruitQuantity(String fruitName) {
        int totalQuantity = fruits.stream().filter(f -> f.getFruitName().equalsIgnoreCase(fruitName))
                .mapToInt(FruitBasket::getQuantity)
                .sum();
        if(totalQuantity == 0) {
            throw new FruitTypeNotFoundException(fruitName);
        }

        return new FruitQuantityDTO(fruitName, totalQuantity);
    }
}
