package com.indivaragroup.spring_challenge.service;

import com.indivaragroup.spring_challenge.interfacing.Animal;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class AnimalService {
    private final Animal animal;
    public AnimalService(@Qualifier("DogSound") Animal animal) {
        this.animal = animal;
    }

    public String getSound() {
        return animal.sound();
    }
}
