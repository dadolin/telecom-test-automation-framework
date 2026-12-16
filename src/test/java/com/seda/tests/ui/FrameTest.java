package com.seda.tests.ui;


import com.seda.framework.base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import java.util.Set;

import org.testng.annotations.Test;

public class FrameTest extends BaseTest {
    @Test
    public void clearIframeTest() {
        driver.get("https://the-internet.herokuapp.com/iframe");

        driver.switchTo().frame("mce_0_ifr");
        driver.findElement(By.id("tinymce")).clear();
        driver.findElement(By.id("tinymce")).sendKeys("TUBITAK Test Engineer");
        String text = driver.findElement(By.id("tinymce")).getText();
        driver.switchTo().defaultContent();


        Assert.assertEquals(text,"TUBITAK Test Engineer");


    }
    @Test
    public void windowTest(){
        driver.get("https://the-internet.herokuapp.com/windows");

        //Ana pencerenin idsini alma
        String mainWindow= driver.getWindowHandle();

        driver.findElement(By.linkText("Click Here")).click();

        //tum pencere idleri
        Set <String> allWindows = driver.getWindowHandles();

        //Ana pencere dışındakine geç
        for(String window: allWindows){
            if(!(window.equals(mainWindow))){
                driver.switchTo().window(window);

            }
        }

        String newTitle = driver.getTitle();
        Assert.assertEquals(newTitle, "New Window");

        driver.close();
        driver.switchTo().window(mainWindow);

    }
}
