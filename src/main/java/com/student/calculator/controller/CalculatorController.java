package com.student.calculator.controller;

import com.student.calculator.service.CalculatorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculatorController {

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping("/add")
    public int add(@RequestParam int a, @RequestParam int b) {
        return calculatorService.add(a,b);
    }

    @GetMapping("/subtract")
    public int subtract(@RequestParam int a, @RequestParam int b) {
        return calculatorService.subtract(a,b);
    }

    @GetMapping("/multiply")
    public int multiply(@RequestParam int a, @RequestParam int b){
        return calculatorService.multiply(a,b);
    }

    @GetMapping("/divide")
    public int divide(@RequestParam int a, @RequestParam int b){
        return calculatorService.divide(a,b);
    }
    }


