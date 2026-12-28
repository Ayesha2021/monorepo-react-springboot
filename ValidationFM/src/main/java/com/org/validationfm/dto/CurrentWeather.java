package com.org.validationfm.dto;

 public record CurrentWeather(

        double temperature,
        double windspeed,
        double winddirection,
        int weathercode,
        int is_day, 
        String time
    ){}