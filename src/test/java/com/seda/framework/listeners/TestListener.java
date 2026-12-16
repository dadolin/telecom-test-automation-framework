package com.seda.framework.listeners;

import com.seda.framework.base.BaseTest;
import com.seda.framework.utils.ScreenshotUtil;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        // Testin çalıştığı sınıfın nesnesini al
        Object testInstance = result.getInstance();

        //Test sınıfı BaseTest'ten turemiş mi?
        if(testInstance instanceof BaseTest){
            BaseTest baseTest = (BaseTest) testInstance;

            //testtin kullandığı driver
            WebDriver driver = baseTest.getDriver();
            if(driver !=null){
                // Test metodunun adını dosya adına ekle
                String fileName = result.getName() + "_" + System.currentTimeMillis();

                try{
                    ScreenshotUtil.takeScreenshot(driver,fileName);
                    System.out.println("Test başarısız! Screenshot alındı: " + fileName);

                }
                catch (IOException e) {
                    e.printStackTrace();

                }
            }
        }
    }
}
