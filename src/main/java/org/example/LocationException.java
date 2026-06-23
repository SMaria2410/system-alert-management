package org.example;

public class LocationException extends Exception {
    //mesaj custom pentru exceptie
    public LocationException() {
        super("LocationException: Country is missing.");
    }
}
