package com.weatherforecast;

import java.net.http.HttpResponse;
import java.util.List;

import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.weatherforecast.model.CurrentCondition;
import com.weatherforecast.model.Location;


public class WeatherService {
    private static APIClient apiClient = new APIClient();

    List<Location> getLocations(String city) {
        String url = "/locations/v1/cities/search?q=" + city;

        try {
            HttpResponse<String> response = apiClient.sendRequest(url);

            if (response.statusCode() == 200) {
                ObjectMapper objectMapper = JsonMapper.builder()
                    .enable(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES)
                    .build();

                List<Location> locations = objectMapper.readValue(
                    response.body(),
                    new TypeReference<List<Location>>() {}
                );
                return locations;
            } else {
                throw new APIException("Failed with status code " + response.statusCode());
            }
        } catch (Exception e) {
            throw new APIException("Failed", e);
        }
    }

    
    List<CurrentCondition> getConditions(String locationKey) {
        String url = "/currentconditions/v1/" + locationKey;

        try {
            HttpResponse<String> response = apiClient.sendRequest(url);

            if (response.statusCode() == 200) {
                ObjectMapper objectMapper = JsonMapper.builder()
                    .enable(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES)
                    .build();

                List<CurrentCondition> currentCondition = objectMapper.readValue(
                    response.body(),
                    new TypeReference<List<CurrentCondition>>() {}
                );
                return currentCondition;
            } else {
                throw new APIException("Failed with status code " + response.statusCode());
            }
        } catch (Exception e) {
            throw new APIException("Failed", e);
        }
    }
}
