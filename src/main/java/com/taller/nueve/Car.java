package com.taller.nueve;

public class Car extends Vehicle {
    
    public Car(String name) {
        super(tipoVehicle.CAR, name);
    }

    @Override
    public void describe() {
        System.out.println("---- VEHICUO -----");
        System.out.println("Tipo: " + tipo);
        System.out.println("Nombre: " + name);
    }
}
