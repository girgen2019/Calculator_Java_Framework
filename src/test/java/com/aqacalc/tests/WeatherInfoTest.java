package com.aqacalc.tests;

import com.aqacalc.BaseTest;
import com.aqacalc.api.WeatherClient;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class WeatherInfoTest extends BaseTest {
    private final WeatherClient weatherClient = new WeatherClient();
    @Test
    @DisplayName("Get weather date")
    void shouldShowWeatherDateFromApi(){
        var apiWetherDate = weatherClient.getWeatherDate();
        mainPage.getHeaderOfCalculator().shouldHaveWeatherDate(apiWetherDate);
    }
}
