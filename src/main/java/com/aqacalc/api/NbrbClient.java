package com.aqacalc.api;

import static io.restassured.RestAssured.given;

public class NbrbClient {

    public String getUsdRateDate() {
        return given()
                .when()
                .get("https://api.nbrb.by/exrates/rates/431")
                .then()
                .statusCode(200)
                .extract()
                .path("Date");

    }

}
