package com.example.slotify;

public class Doctor {

    private String name;
    private String specialty;
    private String rating;
    private String location;
    private String availability;
    private String about;
    private int imageRes;
    private double lat;
    private double lng;

    public Doctor(String name, String specialty, String rating, String location,
                  String availability, String about, int imageRes, double lat, double lng) {
        this.name = name;
        this.specialty = specialty;
        this.rating = rating;
        this.location = location;
        this.availability = availability;
        this.about = about;
        this.imageRes = imageRes;
        this.lat = lat;
        this.lng = lng;
    }

    public String getName() { return name; }
    public String getSpecialty() { return specialty; }
    public String getRating() { return rating; }
    public String getLocation() { return location; }
    public String getAvailability() { return availability; }
    public String getAbout() { return about; }
    public int getImageRes() { return imageRes; }
    public double getLat() { return lat; }
    public double getLng() { return lng; }
}