package com.seda.framework.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverManager {
    private static WebDriver driver;
    public static WebDriver getDriver(String browser){
        if (driver == null){

            if("chrome".equalsIgnoreCase(browser)){
                driver = new ChromeDriver();
            }

            else if ("firefox".equalsIgnoreCase(browser)) {
                driver = new FirefoxDriver();
            }

            else{
                throw new IllegalArgumentException(browser+" desteklenmiyor.");

            }
            driver.manage().window().maximize();

        }
        return driver;
    }

    public static void quitDriver(){
        if (driver != null){
            driver.quit();
            driver = null;
        }
    }
}
