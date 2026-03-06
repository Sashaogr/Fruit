package org.example.sandbox.comparable;

import java.util.ArrayList;
import java.util.Collections;

public class FruitDriver {
    public static void main(String[] args) {
        ArrayList<Fruit> fruits = new ArrayList<>();

        fruits.add(new Fruit("Mango",    5));
        fruits.add(new Fruit("Apple",   12));
        fruits.add(new Fruit("Banana",   3));
        fruits.add(new Fruit("Apple",    7));  // same name, different qty
        fruits.add(new Fruit("Cherry",  20));
        fruits.add(new Fruit("Banana",   1));  // same name, different qty
        fruits.add(new Fruit("Mango",    2));  // same name, different qty

        System.out.println("--- Before Sort ---");
        fruits.forEach(System.out::println);

        Collections.sort(fruits);

        System.out.println("\n--- After Sort ---");
        fruits.stream()
                .forEach(System.out::println);
    }
}

