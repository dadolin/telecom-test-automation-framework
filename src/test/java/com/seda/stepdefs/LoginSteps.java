package com.seda.stepdefs;

import com.seda.framework.config.ConfigReader;
import com.seda.framework.driver.DriverManager;
import com.seda.framework.pages.InventoryPage;
import com.seda.framework.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {
    private LoginPage loginPage;

    @Given("kullanıcı giriş sayfasındadır")
    public void kullaniciGirisSayfasindadir(){
        DriverManager.getDriver().get(ConfigReader.getProperty("url"));
        loginPage = new LoginPage(DriverManager.getDriver());
    }

    @When("{string} ve {string} ile giriş yapar")
    public void ileGirisYapar(String username, String password){
        loginPage.login(username, password);
    }

    @Then("ürünler sayfasını görür")
    public void urunlerSayfasiniGorur(){
        InventoryPage inventoryPage = new InventoryPage(DriverManager.getDriver());
        Assert.assertTrue(inventoryPage.isPageDisplayed(), "Ürünler sayfası açılmadı");
    }

    @Then("{string} hata mesajını görür")
    public void hataMesajiniGorur(String expectedMessage){
        Assert.assertEquals(loginPage.getErrorMessage(), expectedMessage);
    }
}
