package org.example;

public class Factory {
    //cream un membru in functie de userRole
    public User userCreate(String userName, String userRole, String email, String department, String clearanceLevel) {
        switch (userRole) {
            //pt admin
            case "Admin":
                //transformam clearanceLevel din String in Integer
                int clearance = Integer.parseInt(clearanceLevel);
                //cream un nou admin
                return new Admin(userName, userRole, email, department, clearance);

            //pt operator
            case "Operator":
                //cream un nou operator
                return new Operator(userName, userRole, email, department);

            //pt altceva, returnam null
            default:
                return null;
        }
    }
}
