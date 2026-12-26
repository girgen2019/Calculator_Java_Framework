package com.aqacalc.tests;

import com.aqacalc.BaseTest;
import com.aqacalc.api.NbrbClient;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CurrencyRateTest extends BaseTest {
    @Test
    @DisplayName("Show currency rate")
    void shouldShowRateDateFromApi(){
        NbrbClient nbrbClient = new NbrbClient();
        var apiDate = nbrbClient.getUsdRateDate();
        System.out.println("apiDate" + ": " + apiDate);
    }
}
