package com.weatherforecast;

import java.util.List;
import java.util.Scanner;

import com.weatherforecast.model.CurrentCondition;
import com.weatherforecast.model.Location;

public class Main {
    WeatherService weatherService = new WeatherService();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Main app = new Main();  


        System.out.println("------------------------");
        System.out.println("------------------------");
        System.out.println("------WEATHER APP-------");
        System.out.println("------------------------");
        System.out.println("------------------------");

        System.out.println();
        System.out.println();
        System.out.print("Enter City to get location key: ");
        String city = scanner.nextLine();

        List<String> keys = app.getLocationKeys(city);
        System.out.println(keys);



        System.out.print("Enter Location Key: ");
        String locationKey = scanner.nextLine();

        List<CurrentCondition> weather = app.getWeather(locationKey);
        System.out.println(weather);
        
        scanner.close();
    }

    List<String> getLocationKeys (String city) {
        List<Location> locations = weatherService.getLocations(city);
        
        var locationKeys = locations.stream()
                                    .map(location -> location.getKey())
                                    .toList();
        
        return locationKeys;
    }

    List<CurrentCondition> getWeather (String locationKey) {
        List<CurrentCondition> weather = weatherService.getConditions(locationKey);
        return weather;
    }

}