package com.aqacalc.pages;

import com.aqacalc.pages.calculatorForm.CalculatorForm;
import com.codeborne.selenide.Selenide;

public class MainPage {

    private final CalculatorForm calculatorForm = new CalculatorForm();
    private final Header header = new Header();

    public MainPage open() {
        Selenide.open("/");
        return this;
    }

    public MainPage shouldBeLoaded() {
        calculatorForm.shouldBeVisible();
        return this;
    }

    public CalculatorForm getCalculatorForm(){
        return calculatorForm;
    }

    public Header getHeaderOfCalculator(){
        return header;
    }
}