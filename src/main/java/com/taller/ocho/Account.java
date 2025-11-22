package com.taller.ocho;

public class Account {
    protected double saldo, tasaInteres;

    public Account(double tasaInteres) {
        saldo = 100;
        this.tasaInteres = tasaInteres;
    }

    public void deposit(double cantidad) {
        saldo += cantidad;
    }

    public void withDraw(double cantidad) {
        saldo -= cantidad;
        saldo += cantidad * tasaInteres * 1;
    }
}
