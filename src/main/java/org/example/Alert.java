package org.example;

public class Alert {
    //atribute
    private AlertType type;
    private Severity severity;
    private String message;
    private String ipAddress;

    //constructor cu parametri
    public Alert(AlertType type, Severity severity, String message, String ipAddress) {
        this.type = type;
        this.severity = severity;
        this.message = message;
        this.ipAddress = ipAddress;
    }
}
