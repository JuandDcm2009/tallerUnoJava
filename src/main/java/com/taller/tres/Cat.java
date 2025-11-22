package com.taller.tres;

public class Cat extends Animal {
     public Cat(String name) {
        this.name = name;
    }

    @Override
    public void makeSound() {
        System.out.println(name + "Hace MIAAAAAAOOOOOOOOOOUUUUUUUUUUUUUUW");
    }
}
