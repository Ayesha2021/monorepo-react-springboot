package com.org.validationfm.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.org.validationfm.dto.WeatherResponse;

@Service
public class WeatherService {
   // @Autowired
    private final RestClient restClient;

    public WeatherService(RestClient.Builder restClientBuilder){
        this.restClient=restClientBuilder
                        .baseUrl("https://api.open-meteo.com")
                        .build();

    }
  public WeatherResponse getCurrentWeather(double latitude,double longitude)  
    {
        System.out.println("latitude---"+latitude);
        System.out.println("longitude*******  "+longitude);
      return restClient.get()
              .uri(uriBuilder-> uriBuilder
              .path("/v1/forecast")
              .queryParam("latitude",latitude)
              .queryParam("longitude",longitude)
              .queryParam("current_weather",true)
              .build())

          .retrieve()
          .body(WeatherResponse.class);
              }

    public String getWeatherStr(double latitude,double longitude)
    {
      String rawJson = restClient.get()
        .uri(uriBuilder -> uriBuilder
                .path("/v1/forecast")
                .queryParam("latitude", latitude)
                .queryParam("longitude", longitude)
                .queryParam("current_weather", true)
                .build())
        .retrieve()
        .body(String.class);
      System.out.println("Raw Open-Meteo Response: " + rawJson);

return rawJson;
    }          
}
