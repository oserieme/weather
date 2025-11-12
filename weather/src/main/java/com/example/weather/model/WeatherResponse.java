package com.example.weather.model;


import lombok.Data;

@Data
public class WeatherResponse {
    private Main main;
    private Weather[] weather;
    private String name; // city name

    @Data
    public static class Main {
        private double temp;
        private double feels_like;
        private int humidity;
    }

    @Data
    public static class Weather {
        private String description;
    }
}
