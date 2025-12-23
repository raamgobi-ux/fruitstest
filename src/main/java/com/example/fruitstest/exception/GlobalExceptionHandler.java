package com.example.fruitstest.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(FruitTypeNotFoundException.class)
    public ResponseEntity<java.util.Map<String, String>> handlerNotFound(FruitTypeNotFoundException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(java.util.Collections.singletonMap("message", ex.getMessage()));
    }
}
