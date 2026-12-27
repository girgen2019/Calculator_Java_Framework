package com.aqacalc.api;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static io.restassured.RestAssured.given;

public class WeatherClient {

    public String getWeatherDate(){
        LocalDateTime date;
        String siteDate;
        String rawDate = given()
                .when()
                .get("https://api.open-meteo.com/v1/forecast?latitude=53.9508&longitude=27.3387&daily=weather_code,temperature_2m_max,temperature_2m_min,wind_speed_10m_max&timezone=Europe/Minsk&forecast_days=16")
                .then()
                .statusCode(200)
                .extract()
                .path("daily.time[0]");
        date = LocalDateTime.parse(rawDate);
        siteDate = date.format(DateTimeFormatter.ofPattern("dd-MM-uuuu"));
        return siteDate;
    }
}
