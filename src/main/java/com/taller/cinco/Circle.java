package com.taller.cinco;

public class Circle extends Shape {
    private int radio;

    public Circle(String nameShape ,int radio) {
       this.radio = radio; 
       this.nameShape = nameShape;
    }

    @Override
    public void calculateArea() {
        System.out.println((Math.PI * radio) * (Math.PI * radio));
    }

}
