package com.seda.framework.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import com.seda.framework.config.ConfigReader;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver){
        this.driver = driver;
        int timeout = ConfigReader.getIntProperty("timeout",10);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    public WebElement waitForVisibility(By locator) {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

    }

    public WebElement waitForClickable(By locator){
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }


    public void click(By locator){
        waitForClickable(locator).click();
    }

    public void type(By locator, String text){

        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    public String getText(By locator){
        return waitForVisibility(locator).getText();
    }

    public boolean isDisplayed(By locator){
        return waitForVisibility(locator).isDisplayed();
    }

    public boolean isElementPresent(By locator){

            try {
                return isDisplayed(locator);
            } catch (TimeoutException e) {
                return false ;           // süre doldu, eleman yok
            }
        }
    }



