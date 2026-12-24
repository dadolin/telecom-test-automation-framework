package com.seda.stepdefs;

import com.seda.framework.config.ConfigReader;
import com.seda.framework.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {
    private static final Logger log = LogManager.getLogger(Hooks.class);

    @Before("not @api")
    public void setUp(Scenario scenario){
        log.info("Senaryo başlıyor: {}", scenario.getName());
        DriverManager.initDriver(ConfigReader.getProperty("browser"));
    }

    @After("not @api")
    public void tearDown(Scenario scenario){
        try {
            if(scenario.isFailed()){
                byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
                log.error("Senaryo kaldı: {}", scenario.getName());
            }
        }
        finally {
            DriverManager.quitDriver();
        }
    }
}
