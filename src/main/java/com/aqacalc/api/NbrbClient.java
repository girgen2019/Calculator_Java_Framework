package com.aqacalc.api;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static com.aqacalc.api.ApiConfig.request;

public class NbrbClient {

    public String getUsdRateDate() {
        LocalDateTime date;
        String siteDate;
        String rawDate = request()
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
