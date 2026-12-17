package com.seda.framework.base;


import com.seda.framework.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.seda.framework.driver.DriverManager;

public class BaseTest {




    @BeforeMethod(alwaysRun = true)
    public void setup()  {
        String browser = ConfigReader.getProperty("browser");
        String url = ConfigReader.getProperty("url");
        System.out.println("Browser başlatılıyor: " + browser);
         DriverManager.initDriver(browser);
        DriverManager.getDriver().get(url);
        System.out.println("Uygulama açıldı: " + url);


    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(){
        DriverManager.quitDriver();

    }


     public WebDriver getDriver() {

        return DriverManager.getDriver();
    }
}
