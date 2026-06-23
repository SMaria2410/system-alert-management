package org.example;

public class MissingIpAddressException extends Exception {
    //mesaj custom pentru exceptie
    public MissingIpAddressException() {
        super("MissingIpAddressException: Server IP Address was not provided.");
    }
}
