package com.weatherforecast;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class APIClient {
    private static String baseUrl = "https://dataservice.accuweather.com";
    private static String jwtToken = System.getenv("WEATHER_API_KEY");


    HttpResponse<String> sendRequest(String url) {
        System.out.println("Sending API Call here");
        
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + url))
                    .header("Authorization", "Bearer " + jwtToken) 
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(
                request, 
                HttpResponse.BodyHandlers.ofString()
            );
            return response;
        } catch (Exception e) {
            throw new APIException("Failed to send request to: " + baseUrl + url, e);
        }
    }
}
