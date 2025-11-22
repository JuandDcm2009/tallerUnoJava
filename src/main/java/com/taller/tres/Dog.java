package com.taller.tres;

public class Dog extends Animal {

    public Dog(String name) {
        this.name = name;
    }

    @Override
    public void makeSound() {
        System.out.println(name + "Hace WOOF WOOF!");
    }
}
