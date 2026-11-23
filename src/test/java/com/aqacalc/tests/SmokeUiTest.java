package com.aqacalc.tests;

import com.aqacalc.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


public class SmokeUiTest extends BaseTest {

    @Test
    @DisplayName("Открытие главной страницы приложения")
    void shouldOpenMainPageTest() {
        mainPage.shouldBeLoaded();
    }

    @Test
    @DisplayName("Ввод текста в инпут")
    void shouldTypeTextInInput() {
        mainPage.getCalculatorForm()
                .typeText("Hello")
                .shouldHaveText("Hello");
    }

    @Test
    @DisplayName("Отображается USD")
    void shouldShowLabelUSD() {
        mainPage.getCalculatorForm().typeText("Test").shouldShowPrice();
    }


}