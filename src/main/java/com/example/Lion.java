package com.example;

import java.util.List;

public class Lion {

    private boolean hasMane;
    private final Feline feline; // Добавили private final (инкапсуляция)

    // Внедряем зависимость Feline через конструктор
    public Lion(String sex, Feline feline) throws Exception {
        this.feline = feline;

        // Используем switch вместо if-else (теория 5 спринта)
        switch (sex) {
            case "Самец":
                hasMane = true;
                break;
            case "Самка":
                hasMane = false;
                break;
            default:
                // Оставляем текст ошибки как в заготовке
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