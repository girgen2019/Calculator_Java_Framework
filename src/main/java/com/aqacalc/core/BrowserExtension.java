package com.aqacalc.core;

import com.aqacalc.config.AppConfig;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

public class BrowserExtension implements BeforeAllCallback, AfterEachCallback {

    @Override
    public void beforeAll(ExtensionContext context) {
        Configuration.baseUrl = AppConfig.INSTANCE.baseUrl();
        Configuration.browser = AppConfig.INSTANCE.browser();
        Configuration.timeout = AppConfig.INSTANCE.timeout();
        Configuration.browserSize = "1920x1080";
    }

    @Override
    public void afterEach(ExtensionContext context) {
        Selenide.closeWebDriver();
    }
}