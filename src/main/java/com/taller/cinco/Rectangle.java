package com.taller.cinco;

public class Rectangle extends Shape {
    private int alto, ancho;

    public Rectangle(String nameShape ,int alto, int ancho) {
       this.alto = alto; 
       this.ancho = ancho; 
       this.nameShape = nameShape;
    }

    @Override
    public void calculateArea() {
        System.out.println(ancho * alto);
    }
}
