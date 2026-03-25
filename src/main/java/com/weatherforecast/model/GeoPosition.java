package com.weatherforecast.model;

public class GeoPosition {
    private double Latitude;
    private double Longitude;
    private Elevation Elevation;

    public GeoPosition() {
    }

    public double getLatitude() {
        return Latitude;
    }

    public void setLatitude(double latitude) {
        Latitude = latitude;
    }

    public double getLongitude() {
        return Longitude;
    }

    public void setLongitude(double longitude) {
        Longitude = longitude;
    }

    public Elevation getElevation() {
        return Elevation;
    }

    public void setElevation(Elevation elevation) {
        Elevation = elevation;
    }
}