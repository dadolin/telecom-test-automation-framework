package com.seda.tests.ui;
import com.seda.framework.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import org.testng.annotations.Test;

public class CheckboxTest extends BaseTest {
    @Test
    public void verifyFirstCheckboxIsSelected() {
        getDriver().get("https://the-internet.herokuapp.com/checkboxes?utm_source=chatgpt.com");
        WebElement checkBox = getDriver().findElement(By.xpath("//input[@type='checkbox'])[1]"));

        if (!checkBox.isSelected()) {
            checkBox.click();

        }
        Assert.assertTrue(checkBox.isSelected(), "First click checkbox");
    }

    @Test
    public void radioButton(){
        WebElement radioButton = getDriver().findElement(By.cssSelector("input[@value='bank-transfer']"));
        if(!radioButton.isSelected()){
            radioButton.click();
        }
        Assert.assertTrue(radioButton.isSelected(),"click radioButton");


    }
}


