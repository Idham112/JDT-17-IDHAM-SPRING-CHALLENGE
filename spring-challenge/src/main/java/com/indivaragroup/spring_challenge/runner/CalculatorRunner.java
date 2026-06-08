package com.indivaragroup.spring_challenge.runner;

import com.indivaragroup.spring_challenge.service.CalculatorService;
import org.springframework.stereotype.Component;

@Component
public class CalculatorRunner{
    private final CalculatorService calculatorService;

    public CalculatorRunner(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    public void run() {
        System.out.println(calculatorService.add(10, 5));
        System.out.println(calculatorService.sub(10, 5));
        System.out.println(calculatorService.mul(10, 5));
        System.out.println(calculatorService.div(10, 5));
    }
}
