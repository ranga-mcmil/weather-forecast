package com.weatherforecast.model;

public class Elevation {
    private Measurement Metric;
    private Measurement Imperial;

    public Elevation() {
    }

    public Measurement getMetric() {
        return Metric;
    }

    public void setMetric(Measurement metric) {
        Metric = metric;
    }

    public Measurement getImperial() {
        return Imperial;
    }

    public void setImperial(Measurement imperial) {
        Imperial = imperial;
    }
}