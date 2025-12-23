package com.example.fruitstest.service;

import com.example.fruitstest.dto.FruitPriceDTO;
import com.example.fruitstest.dto.FruitQuantityDTO;

public interface FruitService {
    FruitPriceDTO getTotalFruitPrice(String fruitName);
    FruitQuantityDTO getTotalFruitQuantity(String fruitName);
}
