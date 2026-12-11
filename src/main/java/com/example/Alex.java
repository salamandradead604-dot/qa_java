package com.example;

import java.util.List;

public class Alex extends Lion {
    public Alex(Feline feline) throws Exception {
        super("Самец", feline); // Алекс всегда самец
    }

    @Override
    public int getKittens() {
        return 0; // У Алекса нет львят
    }

    public List<String> getFriends() {
        return List.of("Марти", "Глория", "Мелман");
    }

    public String getPlaceOfLiving() {
        return "Нью-Йоркский зоопарк";
    }
}