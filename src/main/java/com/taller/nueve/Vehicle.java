package com.taller.nueve;

public class Vehicle {

    protected tipoVehicle tipo;
    protected String name;

    public Vehicle(tipoVehicle tipo, String name) {
        this.tipo = tipo;
        this.name = name;
    }

    public void describe() {
        System.out.println("---- VEHICUO -----");
        System.out.println("Tipo: " + tipo);
        System.out.println("Nombre: " + name);
    }

    
}
