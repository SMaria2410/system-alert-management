package org.example;

public class User {
    //atribute
    private String name;
    private String role;
    private String email;

    //constructor cu parametri
    public User(String name, String role, String email) {
        this.name = name;
        this.role = role;
        this.email = email;
    }

    //getters
    public String getName() {
        return name;
    }
    public String getRole() {
        return role;
    }
}