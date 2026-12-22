package com.seda.framework.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import com.seda.framework.config.ConfigReader;
import org.openqa.selenium.chrome.ChromeOptions;

public final class DriverManager {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverManager() {}

    public static void initDriver(String browser){
        if (driver.get() != null){
            return;
        }

        // config'deki "true"/"false" metnini boolean'a çevirir. Satır yoksa false olur.
        boolean headless = Boolean.parseBoolean(ConfigReader.getProperty("headless"));

        WebDriver newDriver;
        if ("chrome".equalsIgnoreCase(browser)){
            ChromeOptions options = new ChromeOptions();   // Chrome'un açılış ayarları
            if (headless) {
                // pencere yok, ama sayfa 1920x1080 ekrandaymış gibi yerleşir
                options.addArguments("--headless=new", "--window-size=1920,1080");
            }
            newDriver = new ChromeDriver(options);
        } else if ("firefox".equalsIgnoreCase(browser)) {
            newDriver = new FirefoxDriver();
        }
        else{
            throw new IllegalArgumentException(browser + " desteklenmiyor.");
        }
        driver.set(newDriver);
        if (!headless) {                                   // ! = değil. Pencere varsa büyüt
            newDriver.manage().window().maximize();
        }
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
