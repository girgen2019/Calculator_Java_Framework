package com.aqacalc.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class Header {
    private final SelenideElement rateDate = $("#rate").$(".rate__date");

    public Header shouldHaveRateDate(String dateOfRate){
        rateDate.shouldHave(text(dateOfRate));
        return this;
    }

}
