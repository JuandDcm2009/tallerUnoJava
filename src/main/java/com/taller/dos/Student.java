package com.taller.dos;

public class Student extends Person {
    public int grade;

    public Student(int grade) {
        this.grade = grade;
    }

    public void study() {
        System.out.println(name + " esta estudiando bien juicioso..");
    }
    
}
