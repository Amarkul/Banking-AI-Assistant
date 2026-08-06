package com.ai.tool.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class WeatherTool {

    public record WeatherResponse(String city,double v,String condition,int humidity) {}

    private static final String[] CONDITIONS = {
            "Sunny", "Cloudy", "Rainy", "Windy", "Partly Cloudy", "Stormy", "Foggy"
    };

    @Tool(description = "Get the current weather for a given city")
    public WeatherResponse getWeather(
            @ToolParam(description = "Name of the city, e.g. Pune") String city) {

        Random random = new Random();
        double temperature = 15 + (random.nextDouble() * 25); // 15°C to 40°C
        String condition = CONDITIONS[random.nextInt(CONDITIONS.length)];
        int humidity = 30 + random.nextInt(60); // 30% to 90%

        return new WeatherResponse(
                city,
                Math.round(temperature * 10) / 10.0,
                condition,
                humidity
        );
    }
}
