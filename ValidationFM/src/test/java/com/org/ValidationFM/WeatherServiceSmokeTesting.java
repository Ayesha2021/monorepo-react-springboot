package com.org.ValidationFM;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestClient;
/*
 * 
 * server is already running at http://localhost:8080 testing client check against that exact live URL without Spring spinning up a test context
 */

public class WeatherServiceSmokeTesting {
	
	private final RestClient restClient = RestClient.create("http://localhost:8080");
	
	@Test
	void testLiveAPI()
	{
		String responseStr =restClient.get()
				.uri("/api/currentWeather?latitude=40.4512&longitude=-74.37477")
				.retrieve()
				.body(String.class);
		
		assertThat(responseStr).contains("temperature");
	}

}
