package com.seda.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class InventoryPage extends BasePage {

    private By sortDropdown = By.className("product_sort_container");
    private final By productsTitle = By.cssSelector("[data-test='title']");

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
}
