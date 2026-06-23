package org.example;

public class Location {
    //campuri obligatorii
    private String country;
    //campuri optionale
    private String city;
    private String address;
    private Double latitude;
    private Double longitude;

    //constructor cu parametri
    public Location(String country, String city, String address, Double latitude, Double longitude) {
        this.country = country;
        this.city = city;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
    }
}
