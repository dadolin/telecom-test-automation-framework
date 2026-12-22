package com.seda.framework.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public final class DriverManager {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverManager() {}

    public static void initDriver(String browser){
        if (driver.get() != null){
            return;
        }

        WebDriver newDriver;
        if ("chrome".equalsIgnoreCase(browser)){
            newDriver = new ChromeDriver();
        } else if ("firefox".equalsIgnoreCase(browser)) {
            newDriver = new FirefoxDriver();
        }
        else{
            throw new IllegalArgumentException(browser + " desteklenmiyor.");

        }
        driver.set(newDriver);
        //newDriver.manage().window().maximize();

    }

    public static WebDriver getDriver(){
        WebDriver current = driver.get();
        if (current == null) {
            throw new IllegalStateException("Driver başlatılmadı. Önce initDriver() çağrılmalı.");
        }
        return current;

    }

    public static void quitDriver() {
        WebDriver current = driver.get();
        if (current != null) {
            current.quit();
            driver.remove();
        }
    }
}
