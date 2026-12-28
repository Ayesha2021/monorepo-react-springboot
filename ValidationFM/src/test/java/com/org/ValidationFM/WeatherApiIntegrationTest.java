package com.org.ValidationFM;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class WeatherApiIntegrationTest {

    @Autowired
    private RestTestClient restTestClient;

    @Test
    void liveEndpoint_returnsCurrentWeather() {
        restTestClient.get()
                .uri("/api/currentWeather?latitude=40.4512&longitude=-74.37477")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.latitude").isNumber()
                .jsonPath("$.current_weather.temperature").isNumber();
    }
}
