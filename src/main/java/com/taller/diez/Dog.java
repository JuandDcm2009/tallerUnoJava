package com.taller.diez;

public class Dog extends Animal{
    
    public Dog(String animalName) {
        super(animalName);
    }

    @Override
    public void makeSound() {
        System.out.println("Perro hace WAU WAU");
    }
}
