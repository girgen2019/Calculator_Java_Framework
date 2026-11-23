package com.aqacalc.config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.ConfigFactory;

@Config.Sources({
        "system:properties",
        "classpath:config.properties"
})
public interface AppConfig extends Config {

    AppConfig INSTANCE = ConfigFactory.create(AppConfig.class);

    @Key("baseUrl")
    @DefaultValue("https://girgen2019.github.io/Calculate-the-cost-of-letters-V2/")
    String baseUrl();

    @Key("browser")
    @DefaultValue("chrome")
    String browser();

    @Key("timeout")
    @DefaultValue("6000")
    long timeout();
}