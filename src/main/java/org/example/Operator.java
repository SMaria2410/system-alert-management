package org.example;

public class Operator extends User {
    //atribut suplimentar
    private String department;

    //constructor cu toti parametrii
    public Operator(String name, String role, String email, String department) {
        super(name, role, email);
        this.department = department;
    }
}