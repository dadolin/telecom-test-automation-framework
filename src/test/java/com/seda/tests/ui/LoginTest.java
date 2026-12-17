package com.seda.tests.ui;


import com.seda.framework.base.BaseTest;
import com.seda.framework.pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.seda.framework.pages.LoginPage;
import com.seda.framework.utils.ScreenshotUtil;

import org.testng.annotations.Listeners;
import com.seda.framework.listeners.TestListener;

import java.io.IOException;

@Listeners(TestListener.class)
public class LoginTest extends BaseTest {

    @Test(groups = {"smoke"})
    public void verifySuccessfulLogin() throws IOException {


        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("standard_user", "secret_sauce");

        String actualUrl = getDriver().getCurrentUrl();
        Assert.assertTrue(actualUrl.contains("inventory.html"),"Login was not successful!");

        ScreenshotUtil.takeScreenshot(getDriver(), "login-test");

    }

    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {

        return new Object[][] {
                {"standard_user", "wrong_password"},
                {"invalid_user", "secret_sauce"},
                {"standard_user", "12345"}
        };
    }
    @Test(dataProvider = "invalidLoginData", groups = {"regression"})
    public void verifyInvalidLoginShowsError(String username, String password){



        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(username,password);
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Hata mesajı görünmedi!");

        String actualMessage = loginPage.getErrorMessage();

        String expectedMessage = "Epic sadface: Username and password do not match any user in this service";

        Assert.assertEquals(actualMessage,expectedMessage, "Hata Mesajı beklenenle eşleşmiyor");



    }
    @Test (groups = {"regression"})
    public void dropDown(){

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(getDriver());
        inventoryPage.selectSortOption("lohi");

        Assert.assertEquals(inventoryPage.getSelectedSortOption(), "Price (low to high)", "test failed!");


    }



}

