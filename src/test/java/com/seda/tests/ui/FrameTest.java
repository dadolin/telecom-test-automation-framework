package com.seda.tests.ui;


import com.seda.framework.base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import java.util.Set;

import org.testng.annotations.Test;

public class FrameTest extends BaseTest {
    @Test
    public void clearIframeTest() {
        getDriver().get("https://the-internet.herokuapp.com/iframe");

        getDriver().switchTo().frame("mce_0_ifr");
        getDriver().findElement(By.id("tinymce")).clear();
        getDriver().findElement(By.id("tinymce")).sendKeys("TUBITAK Test Engineer");
        String text = getDriver().findElement(By.id("tinymce")).getText();
        getDriver().switchTo().defaultContent();


        Assert.assertEquals(text,"TUBITAK Test Engineer");


    }
    @Test
    public void windowTest(){
        getDriver().get("https://the-internet.herokuapp.com/windows");

        //Ana pencerenin idsini alma
        String mainWindow= getDriver().getWindowHandle();

        getDriver().findElement(By.linkText("Click Here")).click();

        //tum pencere idleri
        Set <String> allWindows = getDriver().getWindowHandles();

        //Ana pencere dışındakine geç
        for(String window: allWindows){
            if(!(window.equals(mainWindow))){
                getDriver().switchTo().window(window);

            }
        }

        String newTitle = getDriver().getTitle();
        Assert.assertEquals(newTitle, "New Window");

        getDriver().close();
        getDriver().switchTo().window(mainWindow);

    }
}
