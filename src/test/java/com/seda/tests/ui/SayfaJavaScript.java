package com.seda.tests.ui;

import org.openqa.selenium.JavascriptExecutor;
import com.seda.framework.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SayfaJavaScript extends BaseTest {
    @Test
    public void scrollToBottomAndTop(){
        driver.get("https://the-internet.herokuapp.com/large");
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // sayfayı aşağı kaydırma
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        js.executeScript("window.scrollTo(0,0)");
    }

    @Test
    public void scrollToTableAndBackToHeading(){
        driver.get("https://the-internet.herokuapp.com/large");
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement table = driver.findElement(By.id("large-table"));
        //tabloya kadar aşağı in
        js.executeScript("arguments[0].scrollIntoView(true)",table);

        //tablo gorunur mu
        Assert.assertTrue(table.isDisplayed());

        //başlığa geri donme
        WebElement heading = driver.findElement(By.tagName("h3"));
        js.executeScript("arguments[0].scrollIntoView(true)",heading);

        Assert.assertTrue(heading.isDisplayed());
    }

    @Test
    public void changeInput(){
        driver.get("https://the-internet.herokuapp.com/login)");
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));

        js.executeScript("arguments[0].value='tomsmith'", username);
        js.executeScript("arguments[0].value='SuperSecretPassword!'", password);

        String actualUserName = username.getAttribute("value");
        String actualPassword = password.getAttribute("value");

        Assert.assertEquals(actualUserName, "tomsmith");
        Assert.assertEquals(actualPassword, "SuperSecretPassword!");



    }
}
