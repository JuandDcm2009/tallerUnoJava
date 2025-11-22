package com.taller.nueve;

public class Bike extends Vehicle{
    public Bike(String name) {
        super(tipoVehicle.BIKE, name);
    }

    @Override
    public void describe() {
        System.out.println("---- VEHICUO -----");
        System.out.println("Tipo: " + tipo);
        System.out.println("Nombre: " + name);
    }
}
