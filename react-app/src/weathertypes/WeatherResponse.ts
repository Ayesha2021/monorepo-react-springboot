import { CurrentWeather } from "./CurrentWeather";

export interface WeatherResponse {
  latitude: number;
  longitude: number;
  current_weather: CurrentWeather;
}