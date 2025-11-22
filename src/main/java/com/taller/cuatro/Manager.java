package com.taller.cuatro;

public class Manager extends Employee {
    private String departament;

    public Manager(String name, int salary, String departament) {
        super(name, salary);
        this.departament = departament;
    }


}
