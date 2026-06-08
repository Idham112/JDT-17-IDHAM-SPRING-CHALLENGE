package com.indivaragroup.spring_challenge.service;

import com.indivaragroup.spring_challenge.interfacing.Animal;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Cat implements Animal {

    @Override
    public String sound() {
        return "Meow";
    }
}
