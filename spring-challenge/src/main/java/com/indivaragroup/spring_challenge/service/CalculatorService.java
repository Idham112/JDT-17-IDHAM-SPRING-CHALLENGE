package com.indivaragroup.spring_challenge.service;

import org.springframework.stereotype.Component;

@Component
public class CalculatorService {
    public String add(int a, int b) {

        return a + " + " + b + " = " + (a + b);
    }

    public String sub(int a, int b) {
        return a + " - " + b + " = " + (a - b);
    }

    public String mul(int a, int b) {
        return a + " * " + b + " = " + (a * b);
    }

    public String div(int a, int b) {
        return a + " / " + b + " = " + (a / b);
    }
}
