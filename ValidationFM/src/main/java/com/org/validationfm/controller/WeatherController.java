package com.org.validationfm.controller;
import com.org.validationfm.dto.WeatherResponse;
import com.org.validationfm.service.WeatherService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:5173,http://localhost:8081")
public class WeatherController {
    
    
    private final WeatherService weatherService;
    public  WeatherController( WeatherService weatherService){
            this.weatherService = weatherService;
    }

    @GetMapping
    @RequestMapping("/api/currentWeather")
    public WeatherResponse getWeather(
      @RequestParam(defaultValue="40.4593") double latitude,
      @RequestParam(defaultValue="-74.3609")  double longitude
    ){
       return weatherService.getCurrentWeather(latitude,longitude);
    }

    @GetMapping
    @RequestMapping("/api/currentWeatherStr")
    public String getWeatherStr(
      @RequestParam(defaultValue="40.4593") double latitude,
      @RequestParam(defaultValue="-74.36109")  double longitude
    ){
       return weatherService.getWeatherStr(latitude,longitude);
    }

    

}
