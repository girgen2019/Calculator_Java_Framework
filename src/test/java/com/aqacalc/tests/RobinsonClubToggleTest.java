package com.aqacalc.tests;

import com.aqacalc.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class RobinsonClubToggleTest extends BaseTest {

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
}
