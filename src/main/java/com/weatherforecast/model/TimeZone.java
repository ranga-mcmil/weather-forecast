package com.weatherforecast.model;

public class TimeZone {
    private String Code;
    private String Name;
    private double GmtOffset;
    private boolean IsDaylightSaving;
    private Object NextOffsetChange;

    public TimeZone() {
    }

    public String getCode() {
        return Code;
    }

    public void setCode(String code) {
        Code = code;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public double getGmtOffset() {
        return GmtOffset;
    }

    public void setGmtOffset(double gmtOffset) {
        GmtOffset = gmtOffset;
    }

    public boolean isIsDaylightSaving() {
        return IsDaylightSaving;
    }

    public void setIsDaylightSaving(boolean daylightSaving) {
        IsDaylightSaving = daylightSaving;
    }

    public Object getNextOffsetChange() {
        return NextOffsetChange;
    }

    public void setNextOffsetChange(Object nextOffsetChange) {
        NextOffsetChange = nextOffsetChange;
    }
}