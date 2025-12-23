package com.example.fruitstest.exception;

public class FruitTypeNotFoundException extends RuntimeException {
    public FruitTypeNotFoundException(String fruitName) {

        super("Fruit Not Found:" +fruitName);
    }
}
