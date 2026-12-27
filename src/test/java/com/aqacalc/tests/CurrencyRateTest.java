package com.aqacalc.tests;

import com.aqacalc.BaseTest;
import com.aqacalc.api.NbrbClient;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CurrencyRateTest extends BaseTest {
    private final NbrbClient nbrbClient = new NbrbClient();

    @Test
    @DisplayName("Rate date in header matches NBRB API")
    void shouldShowRateDateFromApi() {
        var apiDate = nbrbClient.getUsdRateDate();
        mainPage.getHeaderOfCalculator().shouldHaveRateDate(apiDate);
    }


}
