package com.aqacalc.api;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class NbrbRatesTest {
    @Test
    @DisplayName("Get USD rate from NBRB")
    void shouldReturnUSDRate() {
        given()
                .when()
                .get("https://api.nbrb.by/exrates/rates/431")
                .then()
                .statusCode(200)
                .body("Cur_Abbreviation", equalTo("USD"));
    }
}