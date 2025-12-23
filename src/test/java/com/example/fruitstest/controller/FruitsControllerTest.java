package com.example.fruitstest.controller;

import com.example.fruitstest.dto.FruitPriceDTO;
import com.example.fruitstest.dto.FruitQuantityDTO;
import com.example.fruitstest.service.FruitService;
import com.example.fruitstest.exception.FruitTypeNotFoundException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class FruitsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FruitService fruitService;

    @Autowired
    private ObjectMapper objectMapper;


    @Test
    void getTotalFruitPrice_success() throws Exception {

        FruitPriceDTO dto = new FruitPriceDTO("apple", new BigDecimal("29.97"));

        Mockito.when(fruitService.getTotalFruitPrice("apple"))
                .thenReturn(dto);

        mockMvc.perform(get("/fruits/apple/price")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fruitName").value("apple"))
                .andExpect(jsonPath("$.totalPrice").value(29.97));
    }


    @Test
    void getTotalFruitQuantity_success() throws Exception {

        FruitQuantityDTO dto = new FruitQuantityDTO("banana", 30);

        Mockito.when(fruitService.getTotalFruitQuantity("banana"))
                .thenReturn(dto);

        mockMvc.perform(get("/fruits/banana/quantity")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fruitName").value("banana"))
                .andExpect(jsonPath("$.totalQuantity").value(30));
    }


    @Test
    void getTotalFruitPrice_fruitNotFound() throws Exception {

        Mockito.when(fruitService.getTotalFruitPrice("mango"))
                .thenThrow(new FruitTypeNotFoundException("Fruit not found: mango"));

        mockMvc.perform(get("/fruits/mango/price")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Fruit Not Found:Fruit not found: mango"));
    }
}
