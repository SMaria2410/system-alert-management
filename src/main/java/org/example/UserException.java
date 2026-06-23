package org.example;

public class UserException extends Exception {
    //mesaj custom pentru exceptie
    public UserException() {
        super("UserException: Name and role can't be empty.");
    }
}
