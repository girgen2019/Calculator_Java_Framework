package com.aqacalc.tests;

import com.aqacalc.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class RobinsonClubTest extends BaseTest {
    @Test
    @DisplayName("Enable robinson toggle")
    void shouldCheckEnableRobinsonToggle(){
        mainPage.getCalculatorForm().setRobinsonClub(true).shouldHaveRobinsonClubOn();
    }

    @Test
    @DisplayName("Robinson club is off")
    void shouldDisableRobinsonClub(){
        mainPage.getCalculatorForm().setRobinsonClub(false).shouldHaveRobinsonClubOff();
    }

    @Test
    @DisplayName("Toggle Robinson club able to switch state")
    void shouldHaveRobinsonClubOnOff (){
        mainPage.getCalculatorForm().setRobinsonClub(false).setRobinsonClub(true).shouldHaveRobinsonClubOn();
    }

    @Test
    @DisplayName("Visible empty state when the page loaded")
    void shouldHaveEmptyStateAtLoaded(){
        mainPage.getCalculatorForm().shouldShowEmptyState();
    }

    @Test
    @DisplayName("Price disappears when text is replaced with a space")
    void shouldHidePriceWhenTextReplacedWithSpace(){
        mainPage.getCalculatorForm().typeText("TestTestTest").shouldShowPrice().typeText(" ").shouldShowEmptyState();
    }

    @Test
    @DisplayName("Whitespace-only input shows no price")
    void shouldNotShowPriceForWhitespaceInput() {
        mainPage.getCalculatorForm()
                .typeText("   ").shouldHaveText("   ")
                .shouldShowEmptyState();
    }
}
