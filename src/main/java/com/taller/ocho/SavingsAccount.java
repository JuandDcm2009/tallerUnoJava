package com.taller.ocho;

public class SavingsAccount extends Account{
    
    public SavingsAccount(double tasaInteres) {
        super(tasaInteres);
    }

    public void addInterest(double tasaInteres) {
        this.tasaInteres = tasaInteres;
    }
}
