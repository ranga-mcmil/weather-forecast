package com.weatherforecast.model;
import java.util.List;

public class Location {
    private int Version;
    private String Key;
    private String Type;
    private int Rank;
    private String LocalizedName;
    private String EnglishName;
    private String PrimaryPostalCode;
    private Region Region;
    private Country Country;
    private AdministrativeArea AdministrativeArea;
    private TimeZone TimeZone;
    private GeoPosition GeoPosition;
    private boolean IsAlias;
    private List<SupplementalAdminArea> SupplementalAdminAreas;
    private List<String> DataSets;

    public Location() {
    }

    public int getVersion() {
        return Version;
    }

    public void setVersion(int version) {
        Version = version;
    }

    public String getKey() {
        return Key;
    }

    public void setKey(String key) {
        Key = key;
    }

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }

    public int getRank() {
        return Rank;
    }

    public void setRank(int rank) {
        Rank = rank;
    }

    public String getLocalizedName() {
        return LocalizedName;
    }

    public void setLocalizedName(String localizedName) {
        LocalizedName = localizedName;
    }

    public String getEnglishName() {
        return EnglishName;
    }

    public void setEnglishName(String englishName) {
        EnglishName = englishName;
    }

    public String getPrimaryPostalCode() {
        return PrimaryPostalCode;
    }

    public void setPrimaryPostalCode(String primaryPostalCode) {
        PrimaryPostalCode = primaryPostalCode;
    }

    public Region getRegion() {
        return Region;
    }

    public void setRegion(Region region) {
        Region = region;
    }

    public Country getCountry() {
        return Country;
    }

    public void setCountry(Country country) {
        Country = country;
    }

    public AdministrativeArea getAdministrativeArea() {
        return AdministrativeArea;
    }

    public void setAdministrativeArea(AdministrativeArea administrativeArea) {
        AdministrativeArea = administrativeArea;
    }

    public TimeZone getTimeZone() {
        return TimeZone;
    }

    public void setTimeZone(TimeZone timeZone) {
        TimeZone = timeZone;
    }

    public GeoPosition getGeoPosition() {
        return GeoPosition;
    }

    public void setGeoPosition(GeoPosition geoPosition) {
        GeoPosition = geoPosition;
    }

    public boolean isIsAlias() {
        return IsAlias;
    }

    public void setIsAlias(boolean isAlias) {
        IsAlias = isAlias;
    }

    public List<SupplementalAdminArea> getSupplementalAdminAreas() {
        return SupplementalAdminAreas;
    }

    public void setSupplementalAdminAreas(List<SupplementalAdminArea> supplementalAdminAreas) {
        SupplementalAdminAreas = supplementalAdminAreas;
    }

    public List<String> getDataSets() {
        return DataSets;
    }

    public void setDataSets(List<String> dataSets) {
        DataSets = dataSets;
    }
}