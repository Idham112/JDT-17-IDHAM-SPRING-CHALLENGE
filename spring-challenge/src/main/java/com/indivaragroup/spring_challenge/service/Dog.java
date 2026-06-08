package com.indivaragroup.spring_challenge.service;

import com.indivaragroup.spring_challenge.interfacing.Animal;
import org.springframework.stereotype.Component;

@Component("DogSound")
public class Dog implements Animal {
    @Override
    public String sound() {
        return "Woof";
    }
}
