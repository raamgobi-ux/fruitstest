package com.example.fruitstest.controller;

import com.example.fruitstest.dto.FruitPriceDTO;
import com.example.fruitstest.dto.FruitQuantityDTO;
import com.example.fruitstest.service.FruitService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fruits")
public class FruitsController {

    private final FruitService service;

    public FruitsController(FruitService service) {
        this.service = service;
    }

    @GetMapping("/{type}/price")
    public FruitPriceDTO getTotalFruitPrice(@PathVariable String type) {
        return service.getTotalFruitPrice(type);
    }

    @GetMapping("/{type}/quantity")
    public FruitQuantityDTO getTotalQuantity(@PathVariable String type) {
        return service.getTotalFruitQuantity(type);
    }
}
