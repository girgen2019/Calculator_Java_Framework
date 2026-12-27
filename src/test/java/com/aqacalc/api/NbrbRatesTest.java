package com.aqacalc.api;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.aqacalc.api.ApiConfig.request;
import static org.hamcrest.Matchers.equalTo;

public class NbrbRatesTest {
    @Test
    @DisplayName("Get USD rate from NBRB")
    void shouldReturnUSDRate() {
        request()
                .when()
                .get("https://api.nbrb.by/exrates/rates/431")
                .then()
                .statusCode(200)
                .body("Cur_Abbreviation", equalTo("USD"));
    }
}