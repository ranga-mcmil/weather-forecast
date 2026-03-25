package com.weatherforecast.model;

public class CurrentCondition {
    private String LocalObservationDateTime;
    private long EpochTime;
    private String WeatherText;
    private int WeatherIcon;
    private boolean HasPrecipitation;
    private Object PrecipitationType;
    private boolean IsDayTime;
    private Temperature Temperature;
    private String MobileLink;
    private String Link;

    public CurrentCondition() {
    }

    public String getLocalObservationDateTime() {
        return LocalObservationDateTime;
    }

    public void setLocalObservationDateTime(String localObservationDateTime) {
        LocalObservationDateTime = localObservationDateTime;
    }

    public long getEpochTime() {
        return EpochTime;
    }

    public void setEpochTime(long epochTime) {
        EpochTime = epochTime;
    }

    public String getWeatherText() {
        return WeatherText;
    }

    public void setWeatherText(String weatherText) {
        WeatherText = weatherText;
    }

    public int getWeatherIcon() {
        return WeatherIcon;
    }

    public void setWeatherIcon(int weatherIcon) {
        WeatherIcon = weatherIcon;
    }

    public boolean isHasPrecipitation() {
        return HasPrecipitation;
    }

    public void setHasPrecipitation(boolean hasPrecipitation) {
        HasPrecipitation = hasPrecipitation;
    }

    public Object getPrecipitationType() {
        return PrecipitationType;
    }

    public void setPrecipitationType(Object precipitationType) {
        PrecipitationType = precipitationType;
    }

    public boolean isIsDayTime() {
        return IsDayTime;
    }

    public void setIsDayTime(boolean dayTime) {
        IsDayTime = dayTime;
    }

    public Temperature getTemperature() {
        return Temperature;
    }

    public void setTemperature(Temperature temperature) {
        Temperature = temperature;
    }

    public String getMobileLink() {
        return MobileLink;
    }

    public void setMobileLink(String mobileLink) {
        MobileLink = mobileLink;
    }

    public String getLink() {
        return Link;
    }

    public void setLink(String link) {
        Link = link;
    }

    
}