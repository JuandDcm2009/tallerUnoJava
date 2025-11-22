package com.taller.uno;

public class Car extends Vehicle {
    
    public Car(String marca, String modelo) {
        super(marca, modelo);
    }

    public void honk() {
        System.out.println("pitando...");
    }
}
