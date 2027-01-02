package com.seda.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import java.util.ArrayList;
import java.util.List;

public class InventoryPage extends BasePage {

    private final By sortDropdown = By.className("product_sort_container");
    private final By productsTitle = By.cssSelector("[data-test='title']");
    private static final String PRICE_BY_NAME = "//div[@class='inventory_item'][.//div[text()='%s']]//div[@class='inventory_item_price']";
    private static final String ADD_BUTTON_BY_NAME = "//div[@class='inventory_item'][.//div[text()='%s']]//button";
    private final By cartLink = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public void selectSortOption(String value) {
        // 1) waitForVisibility ile dropdown elemanını al
        WebElement dropdown = waitForVisibility(sortDropdown);

        // 2) new Select(...) ile sarmala
        Select select = new Select(dropdown);

        // 3) selectByValue(value)
        select.selectByValue(value);

    }

    public String getSelectedSortOption() {
        // dropdown'ı bekle, Select ile seçili seçeneğin metnini döndür
        waitForVisibility(sortDropdown);
        WebElement dropdown = waitForVisibility(sortDropdown);
        Select select = new Select(dropdown);
        return select.getFirstSelectedOption().getText();

    }

    public boolean isPageDisplayed(){
      return  isElementPresent(productsTitle);
    }

    public List<String> getSortOptions(){
        Select select = new Select(waitForVisibility(sortDropdown));
        List<String> texts = new ArrayList<>();

        for (WebElement option: select.getOptions()){
            texts.add(option.getText());
        }

        return texts;
    }

    public String getProductPrice(String productName){
        By price = By.xpath(String.format(PRICE_BY_NAME,productName));
        return getText(price);
    }

    public void addToChart(String productName){
        click(By.xpath(String.format(ADD_BUTTON_BY_NAME, productName)));
    }

    public void openCart(){
        click(cartLink);
    }

}
