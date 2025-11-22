package com.taller.diez;

public class Animal {
    protected String animalName;

    public Animal(String animalName) {
        this.animalName = animalName;
    }

    public void makeSound() {
        System.out.println(animalName + " esta haciendo el sonido particular de su especie");

    }

}
