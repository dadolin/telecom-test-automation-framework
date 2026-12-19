package com.seda.framework.listeners;

import com.seda.framework.base.BaseTest;
import com.seda.framework.utils.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;


public class TestListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        log.info("BAŞLADI: {}", result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("GEÇTİ: {}", result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

        //Hatanın kendisi (assert mesajı veya exception) loga yazılır
        log.error("KALDI: {}", result.getName(), result.getThrowable());

        // Testin çalıştığı sınıfın nesnesini al
        Object testInstance = result.getInstance();

        //Test sınıfı BaseTest'ten turemiş mi?
        if (testInstance instanceof BaseTest) {
            BaseTest baseTest = (BaseTest) testInstance;

            //testtin kullandığı driver
            WebDriver driver;

            try {
                driver = baseTest.getDriver();
            } catch (IllegalStateException e) {
                log.warn("Driver yok, screenshot alınamadı: {}", result.getName());
                return;

            }
            try {
                String fileName = result.getName() + "_" + System.currentTimeMillis();
                ScreenshotUtil.takeScreenshot(driver, fileName);
                log.info("Screenshot kaydedildi: {}", fileName);

                byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Allure.attachment("Hata anı - " + result.getName(), "image/png",
                        new ByteArrayInputStream(png), AttachmentOptions.withFileExtension("png"));

            } catch (IOException e) {
                log.warn("Screenshot kaydedilemedi: {}", result.getName(), e);
            }
        }
    }
}

