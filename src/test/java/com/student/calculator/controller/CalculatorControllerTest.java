package com.student.calculator.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CalculatorControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void add() throws Exception {
        mockMvc.perform(get("/add?a=5&b=3"))
                .andExpect(status().isOk())
                .andExpect(content().string("8"));
    }

    @Test
    void subtract() throws Exception {
        mockMvc.perform(get("/subtract?a=10&b=4"))
                .andExpect(status().isOk())
                .andExpect(content().string("6"));
    }

    @Test
    void multiply() throws Exception {
        mockMvc.perform(get("/multiply?a=7&b=6"))
                .andExpect(status().isOk())
                .andExpect(content().string("42"));
    }

    @Test
    void divide() throws Exception {
        mockMvc.perform(get("/divide?a=20&b=5"))
                .andExpect(status().isOk())
                .andExpect(content().string("4"));
    }

}