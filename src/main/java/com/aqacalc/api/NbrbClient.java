package com.aqacalc.api;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static io.restassured.RestAssured.given;

public class NbrbClient {

    public String getUsdRateDate() {
        LocalDateTime date;
        String siteDate;
        String rawDate = given()
                .when()
                .get("https://api.nbrb.by/exrates/rates/431")
                .then()
                .statusCode(200)
                .extract()
                .path("Date");
        date = LocalDateTime.parse(rawDate);
        siteDate = date.format(DateTimeFormatter.ofPattern("dd.MM.uuuu"));
        return siteDate;

    }

}
