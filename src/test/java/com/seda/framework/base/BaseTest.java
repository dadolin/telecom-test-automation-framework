package com.seda.framework.base;


import com.seda.framework.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.seda.framework.driver.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseTest {

    private static final Logger log = LogManager.getLogger(BaseTest.class);


    @BeforeMethod(alwaysRun = true)
    public void setup()  {
        String browser = ConfigReader.getProperty("browser");
        String url = ConfigReader.getProperty("url");
        log.info("Browser başlatılıyor: {}", browser);
         DriverManager.initDriver(browser);
        DriverManager.getDriver().get(url);
        log.info("Uygulama açıldı: {}", url);


    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(){
        log.info("Driver kapatılıyor");
        DriverManager.quitDriver();

    }


     public WebDriver getDriver() {

        return DriverManager.getDriver();
    }
}
