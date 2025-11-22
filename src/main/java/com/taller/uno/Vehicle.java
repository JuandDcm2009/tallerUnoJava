package com.taller.uno;

public class Vehicle {
    private String marca, modelo;

    public Vehicle(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public void move() { 
        System.out.println(marca + " se esta moviendo..");
    }

}
