package com.aqacalc.pages.calculatorForm;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class CalculatorForm {

    private final SelenideElement textInput = $("#input");
    private final SelenideElement priceNoPyroUSD = $("#output").$(".price-card__usd");
    private final SelenideElement robinsonToggleIsEnable = $("#robinson");
    private final SelenideElement robinsonToggleTrack = robinsonToggleIsEnable.closest("label");
    private final SelenideElement emptyState = $("#output").$(".result__empty");

    public CalculatorForm shouldBeVisible() {
        textInput.shouldBe(visible);
        return this;
    }

    public CalculatorForm shouldHaveText(String input) {
        textInput.shouldHave(value(input));
        return this;
    }

    public CalculatorForm typeText(String inputValue) {
        textInput.setValue(inputValue);
        return this;
    }

    public CalculatorForm shouldShowPrice(){
        priceNoPyroUSD.shouldHave(text("USD"));
        return this;
    }

    public CalculatorForm setRobinsonClub (boolean enabled){
        boolean isOn = robinsonToggleIsEnable.isSelected();
        if( isOn != enabled){
            robinsonToggleTrack.click();
        }
        return this;
    }

    public CalculatorForm shouldHaveRobinsonClubOff() {
        robinsonToggleIsEnable.shouldNotBe(checked);
        return this;
    }

    public CalculatorForm shouldHaveRobinsonClubOn() {
        robinsonToggleIsEnable.shouldBe(checked);
        return this;
    }

    public CalculatorForm shouldShowEmptyState() {
        emptyState.shouldHave(text("Type an inscription to see the price"));
        priceNoPyroUSD.shouldNotBe(visible);
        return this;
    }
}
