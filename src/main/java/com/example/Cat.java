package com.example;

import java.util.List;

public class Cat {
    private final Predator predator; // Сделали приватным, как учили

    public Cat(Feline feline) {
        this.predator = feline;
    }

    public String getSound() {
        return "Мяу";
    }

    public List<String> getFood() throws Exception {
        return predator.eatMeat();
    }
}