package com.example.fruitstest.service;

import com.example.fruitstest.datastore.FruitDataStore;
import com.example.fruitstest.exception.FruitTypeNotFoundException;
import com.example.fruitstest.service.impl.FruitServiceimpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class FruitServiceImplTest {
    private FruitService service;

    @BeforeEach
    void setup(){
        FruitDataStore dataStore = new FruitDataStore();
        service = new FruitServiceimpl(dataStore);
    }

    @Test
    void shouldReturnPrice() {
        assertEquals(new BigDecimal("39.98"), service.getTotalFruitPrice("banana").getTotalPrice());
    }

    @Test
    void shouldThrowException() {
        assertThrows(FruitTypeNotFoundException.class, ()-> service.getTotalFruitPrice("grapes"));
    }
}
