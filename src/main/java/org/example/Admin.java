package org.example;

public class Admin extends Operator {
    //atribut suplimentar
    private int clearanceLevel;

    //constructor cu toti parametrii
    public Admin(String name, String role, String email, String department, int clearanceLevel) {
        super(name, role, email, department);
        this.clearanceLevel = clearanceLevel;
    }
}
