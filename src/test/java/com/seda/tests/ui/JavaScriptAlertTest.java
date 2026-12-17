package com.seda.tests.ui;
import com.seda.framework.base.BaseTest;
import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class JavaScriptAlertTest  extends BaseTest {

    @Test
    public void clickAlert(){
        getDriver().get("https://the-internet.herokuapp.com/javascript_alerts?utm_source=chatgpt.com");


        //alert butonuna tıkla
        getDriver().findElement(By.cssSelector("button[onclick='jsAlert()']")).click();

        //alert penceresinin açılmasını bekle
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        //alert mesajını oku
        String actualMessage = alert.getText();

        Assert.assertEquals(actualMessage, "I am a JS Alert");

        //ok butonu
        alert.accept();

        String result = getDriver().findElement(By.id("result")).getText();
        Assert.assertEquals(result, "You successfully clicked an alert");
    }

    @Test
    public void cancelAlert(){
        getDriver().get("https://the-internet.herokuapp.com/javascript_alerts?utm_source=chatgpt.com");
        getDriver().findElement(By.cssSelector("button[onclick='jsConfirm()']")).click();

        WebDriverWait wait = new WebDriverWait(getDriver(),Duration.ofSeconds(10));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        String actualMessage = alert.getText();

        Assert.assertEquals(actualMessage, "I am a JS Confirm");

        alert.dismiss();
        String result = getDriver().findElement(By.id("result")).getText();
        Assert.assertEquals(result, "You clicked: Cancel");


        }

        @Test
        public void promptAlert(){
            getDriver().get("https://the-internet.herokuapp.com/javascript_alerts?utm_source=chatgpt.com");
            getDriver().findElement(By.cssSelector("button[onclick='jsPrompt()']")).click();

            WebDriverWait wait = new WebDriverWait(getDriver(),Duration.ofSeconds(10));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());

            String actualMessage = alert.getText();
            Assert.assertEquals(actualMessage, "I am a JS prompt");

            alert.sendKeys("Telecom Test");
            alert.accept();

            String result = getDriver().findElement(By.id("result")).getText();
            Assert.assertEquals(result, "You entered: Telecom Test");


        }


    }

