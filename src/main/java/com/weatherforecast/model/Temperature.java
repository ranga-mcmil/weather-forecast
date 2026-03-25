package com.weatherforecast.model;

public class Temperature {
    private Measurement Metric;
    private Measurement Imperial;

    public Temperature() {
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