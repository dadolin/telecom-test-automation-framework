package com.seda.stepdefs;

import com.seda.framework.driver.DriverManager;
import com.seda.framework.pages.InventoryPage;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import java.util.List;
import java.util.Map;

public class InventorySteps {
    @Then("sıralama seçenekleri şunlardır:")
    public void siralamaSecenekleriSunlardır(List<String> expedtedOptions){
        InventoryPage inventoryPage = new InventoryPage(DriverManager.getDriver());
        Assert.assertEquals(inventoryPage.getSortOptions(), expedtedOptions);
    }


    @Then("ürün fiyatları şöyledir:")
    public void urunFiyatlariSoyledir(List<Map<String, String>> products) {
        InventoryPage inventoryPage = new InventoryPage(DriverManager.getDriver());
        SoftAssert softAssert = new SoftAssert();
        for (Map<String, String> product : products) {
            String name = product.get("ürün");
            String expectedPrice = product.get("fiyat");
            String actualPrice = inventoryPage.getProductPrice(name);
            softAssert.assertEquals(actualPrice, expectedPrice, name + " fiyatı yanlış");
        }
        softAssert.assertAll();
    }
}
