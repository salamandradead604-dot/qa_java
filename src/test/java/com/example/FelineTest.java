package com.example;

import org.junit.Assert;
import org.junit.Test;
import java.util.List;

public class FelineTest {

    @Test
    public void testEatMeat() throws Exception {
        Feline feline = new Feline();
        List<String> expected = List.of("Животные", "Птицы", "Рыба");
        Assert.assertEquals(expected, feline.eatMeat());
    }

    @Test
    public void testGetFamily() {
        Feline feline = new Feline();
        Assert.assertEquals("Кошачьи", feline.getFamily());
    }

    @Test
    public void testGetKittensDefault() {
        Feline feline = new Feline();
        Assert.assertEquals(1, feline.getKittens());
    }

    @Test
    public void testGetKittensWithParams() {
        Feline feline = new Feline();
        Assert.assertEquals(5, feline.getKittens(5));
    }

    @Test
    public void testGetFoodHerbivore() throws Exception {
        Feline feline = new Feline();
        List<String> expected = List.of("Трава", "Различные растения");
        Assert.assertEquals(expected, feline.getFood("Травоядное"));
    }

    @Test(expected = Exception.class)
    public void testGetFoodInvalidThrowsException() throws Exception {
        Feline feline = new Feline();
        feline.getFood("Неизвестный вид");
    }
}