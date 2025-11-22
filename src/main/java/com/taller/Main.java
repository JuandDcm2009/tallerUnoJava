package com.taller;
import com.taller.diez.*;
import java.util.*;


public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        List<Animal> animales = new ArrayList();
        animales.add(new Cat("Garfield"));
        animales.add(new Dog("Firulais"));
        animales.add(new Bird("Sparrow"));

        animales.forEach(e -> e.makeSound());
    }
}