package com.taller.seis;

public class Bird {
    protected String birdName;

    public Bird(String birdName) {
        this.birdName = birdName;
    }

    public void fly() {
        System.out.println(birdName + " esta volandoo");
    }
}
