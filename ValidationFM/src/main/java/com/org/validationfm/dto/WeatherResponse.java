package com.org.validationfm.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record WeatherResponse(
     double latitude,
    double longitude,
    @JsonProperty("current_weather") CurrentWeather currentWeather
) {}

  
