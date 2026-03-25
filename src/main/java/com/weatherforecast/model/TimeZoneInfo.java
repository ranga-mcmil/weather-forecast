package com.weatherforecast.model;

public class TimeZoneInfo {
    private String Code;
    private String Name;
    private double GmtOffset;
    private boolean IsDaylightSaving;
    private String NextOffsetChange;

    public TimeZoneInfo() {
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

    public void setIsDaylightSaving(boolean isDaylightSaving) {
        IsDaylightSaving = isDaylightSaving;
    }

    public String getNextOffsetChange() {
        return NextOffsetChange;
    }

    public void setNextOffsetChange(String nextOffsetChange) {
        NextOffsetChange = nextOffsetChange;
    }
}