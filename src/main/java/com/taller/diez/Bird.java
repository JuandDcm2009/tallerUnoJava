package com.taller.diez;

public class Bird extends Animal{
    public Bird(String animalName) {
        super(animalName);
    }

    @Override
    public void makeSound() {
        System.out.println("Pajaro hace PIO PIO");
    }
}
