package com.aqacalc.api;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.aqacalc.api.ApiConfig.request;
import static org.hamcrest.Matchers.equalTo;

public class WeatherDataTest {
    @Test
    @DisplayName("Get weather date")
    void shouldReturnWeatherDate(){
        request()
                .when()
                .get("https://api.open-meteo.com/v1/forecast?latitude=53.9508&longitude=27.3387&daily=weather_code,temperature_2m_max,temperature_2m_min,wind_speed_10m_max&timezone=Europe/Minsk&forecast_days=16")
                .then()
                .statusCode(200)
                .body("timezone", equalTo("Europe/Minsk"));
    }
}
