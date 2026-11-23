package com.aqacalc;

import com.aqacalc.core.BrowserExtension;
import com.aqacalc.pages.MainPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(BrowserExtension.class)
public abstract class BaseTest {

    protected MainPage mainPage;

    @BeforeEach
    void openMainPage() {
        mainPage = new MainPage()
                .open();
    }
}
