package com.seda.stepdefs;

import com.seda.context.ScenarioContext;
import com.seda.framework.driver.DriverManager;
import com.seda.framework.pages.CartPage;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.util.Map;

public class CartSteps {

    private final ScenarioContext context;


    public CartSteps(ScenarioContext context) {
        this.context= context;
    }

    @Then("sepette eklediği ürünleri aynı fiyatla görür")
    public void sepetteEkledigiUrunleriAyniFiyatlaGorur() {

        Map<String, String> addedProducts = context.getAddedProducts();


        Assert.assertFalse(addedProducts.isEmpty(), "Senaryoda sepete ürün eklenmemiş");

        CartPage cartPage = new CartPage(DriverManager.getDriver());
        SoftAssert softAssert = new SoftAssert();


        for (String name : addedProducts.keySet()) {
            String listPrice = addedProducts.get(name);
            String cartPrice = cartPage.getProductPrice(name);
            softAssert.assertEquals(cartPrice, listPrice, name + " sepette farklı fiyatta");
        }
        softAssert.assertAll();
    }
}