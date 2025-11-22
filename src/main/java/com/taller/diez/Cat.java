package com.taller.diez;

public class Cat extends Animal{
    public Cat(String animalName) {
        super(animalName);
    }

    @Override
    public void makeSound() {
        System.out.println("Gato hace MIA MIAU");
    }
}
