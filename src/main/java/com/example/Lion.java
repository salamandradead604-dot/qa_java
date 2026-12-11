package com.example;

import java.util.List;

public class Lion {
    private boolean hasMane;
    private final Feline feline; // Инъекция зависимости

    public Lion(String sex, Feline feline) throws Exception {
        this.feline = feline;

        // Используем switch со строками, как в теории 5 спринта
        switch (sex) {
            case "Самец":
                hasMane = true;
                break;
            case "Самка":
                hasMane = false;
                break;
            default:
                // Оставил опечатку как в заготовке
                throw new Exception("Используйте допустимые значения пола животного - самей или самка");
        }
    }

    public int getKittens() {
        return feline.getKittens();
    }

    public boolean doesHaveMane() {
        return hasMane;
    }

    public List<String> getFood() throws Exception {
        return feline.getFood("Хищник");
    }
}