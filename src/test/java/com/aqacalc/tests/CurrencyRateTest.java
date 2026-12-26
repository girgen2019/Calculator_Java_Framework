package com.aqacalc.tests;

import com.aqacalc.BaseTest;
import com.aqacalc.api.NbrbClient;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CurrencyRateTest extends BaseTest {
    @Test
    @DisplayName("Rate date in header matches NBRB API")
    void shouldShowRateDateFromApi() {
        NbrbClient nbrbClient = new NbrbClient();
        var apiDate = nbrbClient.getUsdRateDate();
        mainPage.getHeaderOfCalculator().shouldHaveRateDate(apiDate);
    }
}
