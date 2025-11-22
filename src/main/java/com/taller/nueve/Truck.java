package com.taller.nueve;

public class Truck extends Vehicle {
    public Truck(String name) {
        super(tipoVehicle.TRUCK, name);
    }

    @Override
    public void describe() {
        System.out.println("---- VEHICUO -----");
        System.out.println("Tipo: " + tipo);
        System.out.println("Nombre: " + name);
    }
}
