import React, { useState } from "react";
import axios from "axios";
import { WeatherResponse } from "../weathertypes/WeatherResponse";

export default function CurrentWeather() {
  const [latitude, setLatitude] = useState<string>("40.4593");
  const [longitude, setLongitude] = useState<string>("-74.3609");
  const [weather, setWeather] = useState<WeatherResponse | null>(null);
  const [loading, setLoading] = useState<boolean>(false);
  const [error, setError] = useState<string | null>(null);

  const VITE_WEATHER_API_BASE_URL = import.meta.env.VITE_WEATHER_API_BASE_URL;

  const getCurrentWeather = async (e: React.FormEvent<HTMLFormElement>) => {
    e.preventDefault();
    setLoading(true);
    setError(null);

    try {
      console.log("VITE_WEATHER_API_BASE_URL  should be prefixed with vite");
      console.log(VITE_WEATHER_API_BASE_URL);
      const weatherResponse = await axios.get<WeatherResponse>(
        VITE_WEATHER_API_BASE_URL,
        // "http://localhost:8080/api/currentWeather",
        {
          params: {
            latitude: parseFloat(latitude),
            longitude: parseFloat(longitude),
          },
        },
      );
      setWeather(weatherResponse.data);
    } catch (err) {
      if (axios.isAxiosError(err)) {
        setError(err.response?.data?.message || err.message);
      } else {
        setError("Weather Service Invocation Error...");
      }
    } finally {
      setLoading(false);
    }
  };

  return (
    <div>
      <form onSubmit={getCurrentWeather}>
        <input
          type="text"
          value={latitude}
          onChange={(event) => setLatitude(event.target.value)}
          placeholder="Latitude"
          required
        />
        <input
          type="text"
          value={longitude}
          onChange={(event) => setLongitude(event.target.value)}
          placeholder="Longitude"
          required
        />
        <button type="submit" disabled={loading}>
          {loading ? "Loading...." : "Get Current weather for given Lat/Lon"}
        </button>
      </form>
      {error && <p style={{ color: "red" }}>Error :{error}</p>}

      {weather && (
        <div>
          <h3>
            Current Weather Condition on location : ({weather.latitude},
            {weather.longitude})
          </h3>
          <p>Current Temprature : {weather.current_weather.temperature}</p>
          <p>Wind Speed : {weather.current_weather.windspeed}</p>
          <p>Current Time : {weather.current_weather.time}</p>
        </div>
      )}
    </div>
  );
}
