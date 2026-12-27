package com.aqacalc.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class Header {
    private final SelenideElement rateDate = $("#rate").$(".rate__date");
    private final SelenideElement weatherDate = $("#weatherDateFull");

    public Header shouldHaveRateDate(String dateOfRate){
        rateDate.shouldHave(text(dateOfRate));
        return this;
    }

    public Header shouldHaveWeatherDate(String dateOfWeather){
        weatherDate.shouldHave(text(dateOfWeather));
        return this;
    }

}
