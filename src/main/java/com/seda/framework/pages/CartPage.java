package com.seda.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {


    private static final String PRICE_BY_NAME = "//div[@class='cart_item'][.//div[text()='%s']]//div[@class='inventory_item_price']";

    public CartPage(WebDriver driver) {
        super(driver);
    }


    public String getProductPrice(String productName) {
        return getText(By.xpath(String.format(PRICE_BY_NAME, productName)));
    }
}